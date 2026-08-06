# RAG App — PGVector Setup, Troubleshooting & Verification

This document covers a real issue encountered while running document ingestion against the `pgvector` store, how it was fixed, how to connect to Postgres via pgAdmin, and how to verify embeddings were stored correctly.

---

## 1. Issue: Embedding Dimension Mismatch

**Error:**
```
org.springframework.dao.DataIntegrityViolationException: PreparedStatementCallback;
SQL [INSERT INTO public.vector_store (id, content, metadata, embedding) VALUES (?, ?, ?::jsonb, ?) ...];
ERROR: expected 1536 dimensions, not 1024

org.postgresql.util.PSQLException: ERROR: expected 1536 dimensions, not 1024
```

**Root cause:**
`spring.ai.vectorstore.pgvector.dimensions` was set to `1536` (the size used by OpenAI embedding models like `text-embedding-ada-002`), but the app was actually using **Ollama's `mxbai-embed-large`**, which produces **1024-dimensional** embeddings.

Since `spring.ai.vectorstore.pgvector.initialize-schema=true` only creates the table if it doesn't already exist, the `vector_store` table had already been created with a `vector(1536)` column from an earlier run — so every insert failed with a dimension mismatch.

### Fix

1. **Correct the properties file** to match the actual embedding model's output size:
   ```properties
   spring.ai.vectorstore.pgvector.dimensions=1024
   ```

2. **Drop the existing table** — changing the property alone does not alter an existing table:
   ```sql
   DROP TABLE IF EXISTS public.vector_store;
   ```

3. **Restart the Spring Boot application.** With `initialize-schema=true`, Spring AI recreates the table fresh, this time with `vector(1024)`.

4. **Re-run the document ingestion API call.** It should now succeed.

> ⚠️ **Note:** Always match `spring.ai.vectorstore.pgvector.dimensions` to the actual embedding model in use, not a default/copied value:
> - OpenAI `text-embedding-ada-002` / `text-embedding-3-small` → 1536
> - Ollama `mxbai-embed-large` → 1024
> - Check your specific model's docs if unsure.

---

### Steps to connect to Postgres via pgAdmin

1. Open pgAdmin: [http://localhost:5050](http://localhost:5050)
2. Log in:
    - Email: `admin@admin.com`
    - Password: `admin`
      (from `PGADMIN_DEFAULT_EMAIL` / `PGADMIN_DEFAULT_PASSWORD`)
3. Right-click **Servers** → **Register** → **Server...**
4. **General tab:**
    - Name: any label, e.g. `rag-postgres`
5. **Connection tab:**
    - Host name/address: `postgres` (the **service name**, not `localhost`)
    - Port: `5432` (the **internal container port**, not the host-mapped `5433`)
    - Maintenance database: `ragdb`
    - Username: `postgres`
    - Password: `postgres`
6. Click **Save**

> ⚠️ **Key gotcha:** Use the Docker **service name** (`postgres`) and **internal port** (`5432`) when connecting from pgAdmin — `localhost:5433` only works when connecting from the **host machine**, not from inside another container.

---

## 3. Verifying Embeddings Were Stored

Open the Query Tool in pgAdmin: `ragdb` → **Tools → Query Tool** (or the toolbar icon).

### 3.1 Confirm rows exist
```sql
SELECT COUNT(*) FROM public.vector_store;
```

### 3.2 Inspect content and metadata
```sql
SELECT id, content, metadata FROM public.vector_store LIMIT 5;
```

### 3.3 Confirm embedding dimensions
```sql
SELECT id, vector_dims(embedding) AS dims FROM public.vector_store LIMIT 5;
```
Should return `1024` for every row (matching `spring.ai.vectorstore.pgvector.dimensions`).
If `dims` is `NULL`, embeddings were not generated/stored correctly — recheck the embedding model configuration.

### 3.4 (Optional) Peek at raw embedding values
```sql
SELECT id, embedding FROM public.vector_store LIMIT 1;
```

### 3.5 (Optional) Test similarity search
```sql
SELECT content, embedding <=> '[your_query_vector_here]' AS distance
FROM public.vector_store
ORDER BY distance
LIMIT 5;
```
Requires a pre-generated query embedding vector. Confirms nearest-neighbor search works end-to-end.

---

## Quick Reference Checklist

- [ ] `spring.ai.vectorstore.pgvector.dimensions` matches the actual embedding model's output size
- [ ] If schema already exists with wrong dimensions: `DROP TABLE IF EXISTS public.vector_store;` then restart app
- [ ] pgAdmin connects via Docker **service name** (`postgres`) + **internal port** (`5432`), not `localhost:5433`
- [ ] Verify ingestion via `COUNT(*)`, then `vector_dims(embedding)` to confirm correct dimension count