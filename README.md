# Banking AI Assistant

Banking AI Assistant is a Spring Boot and Spring AI project that combines a
banking microservices platform with practical AI application patterns. It is a
learning and implementation workspace for building secure, scalable banking
experiences that can use conversational AI, retrieval, tool calling, memory,
and the Model Context Protocol (MCP).

## What the project contains

The project has two complementary parts:

- **Banking microservices** for core banking-style operations such as accounts,
  transactions, and notifications.
- **AI application services** that demonstrate chat, streaming responses,
  conversational memory, RAG, tool/function calling, MCP, and agent-oriented
  application design.

## Prerequisites

Install or make available the following before running the banking
microservices on another machine.

| Requirement | Recommended version | Why it is needed |
|---|---:|---|
| Git | Current stable version | Clone the repository |
| JDK | Java 21 | Build and run the Spring Boot services |
| Maven | 3.9+ | Build the Maven multi-module project; the included Maven Wrapper can also be used per service |
| MongoDB Community Server | 7.0+ | Stores account and transaction documents |
| MongoDB Compass | Optional | Inspect and manage local MongoDB data visually |
| Docker Desktop with Docker Compose | Optional | Run the banking service stack in containers |

The AI application modules also require the following when you choose to run
them:

| Requirement | Recommended version | Why it is needed |
|---|---:|---|
| Ollama | Current stable version | Provides locally hosted LLMs for chat, RAG, tools, memory, and MCP examples |
| PostgreSQL with pgvector | Current supported version | Required by the RAG examples that use the pgvector vector store |

### Verify the local tools

Run these commands after installation:

```bash
git --version
java --version
mvn --version
mongod --version
docker --version       # Optional
docker compose version # Optional
ollama --version       # Required only for AI modules
```

### MongoDB connection

Start MongoDB before starting `account-service` or `transaction-service`. For a
local installation, the default connection is:

```text
mongodb://localhost:27017/banking
```

Configure the same value in each service's `application.properties` file:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/banking
```

If MongoDB runs in Docker, use the database container hostname from the Docker
network rather than `localhost` inside application containers.

### Local ports

Ensure these ports are free before starting the core banking services:

| Component | Default port |
|---|---:|
| Eureka Server | 8761 |
| API Gateway | 8000 |
| Account Service | 8001 |
| Transaction Service | 8002 |
| Notification Service | 8003 |
| AI Service | 8084 |
| MongoDB | 27017 |

Keep secrets, database credentials, and LLM API keys out of Git. Provide them
through environment variables or local, untracked configuration files.

## High-level architecture

```text
                              +------------------+
                              |      Clients     |
                              +--------+---------+
                                       |
                                       v
                              +------------------+
                              |   API Gateway    |
                              +--------+---------+
                                       |
                       Service discovery through Eureka
                                       |
       +----------------+--------------+--------------+----------------+
       |                |                             |                |
       v                v                             v                v
+---------------+ +-------------------+     +------------------+ +-------------+
| Account       | | Transaction       |     | Notification     | | AI Service  |
| Service       | | Service           |     | Service          | |             |
+---------------+ +-------------------+     +------------------+ +-------------+

                  AI application capabilities

+----------+  +---------+  +--------+  +---------+  +------------+
| Chat     |  | Memory  |  | RAG    |  | Tools   |  | MCP Client |
| Streaming|  | Service |  | Service|  | Service |  | / Server   |
+----------+  +---------+  +--------+  +---------+  +------------+
```

The API Gateway is intended to be the single entry point for banking APIs.
Eureka enables services to register and discover one another. The transaction
service can communicate with the account service using discovery-based,
load-balanced calls.

## Banking platform

- **Eureka Server** provides service discovery.
- **API Gateway** routes external requests to the banking services.
- **Account Service** manages account data and balances.
- **Transaction Service** supports debit, credit, and transaction-history
  operations.
- **Notification Service** sends banking notifications.
- **AI Service** provides AI-assisted banking functions such as transaction
  analysis and generated responses.

## AI capabilities

The AI services use Spring AI and are designed to work with local models via
Ollama, with room for cloud-model providers as needed.

- Simple and streaming chat APIs
- Session-based conversation memory
- Retrieval-Augmented Generation (RAG) with document ingestion, vector search,
  grounded answers, and sources
- LLM tool/function calling
- MCP server and MCP client over Streamable HTTP
- An agent-service foundation for future orchestration workflows

## Direction

The next evolution is to connect the AI capabilities to the banking platform
through secure, auditable tools. This will enable a banking copilot that can
answer policy questions using RAG and retrieve permitted account or transaction
information, while keeping sensitive or money-moving actions behind explicit
authorization and approval controls.