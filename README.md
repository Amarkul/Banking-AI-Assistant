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