# AI Service (Spring Boot + Spring AI)

## 📌 Overview
This project is a **Spring Boot microservice** that integrates with **Spring AI** to provide intelligent transaction analysis, anomaly detection, and AI-powered endpoints.  
It is designed with a clean architecture to support:
- REST APIs for transaction processing
- AI model integration (OpenAI, Ollama, Hugging Face, etc.)
- Retrieval-Augmented Generation (RAG)
- Tool/function calling
- Logging & monitoring
- Future support for Model Context Protocol (MCP)

---

## 📂 Project Structure

## Supported LLMs & Models
### 🌐 Cloud Providers
- **OpenAI**
    - `gpt-4o` (tools + multimodal)
    - `gpt-4o-mini` (tools + faster/cheaper)
    - `gpt-4-turbo`
    - `gpt-3.5-turbo`
- **Anthropic**
    - `claude-3.5-sonnet` (tools supported)
    - `claude-3.5-haiku` (fast + lightweight)
    - `claude-3-opus` (advanced reasoning)
- **Google DeepMind**
    - `gemini-1.5-pro` (multimodal + tools)
    - `gemini-1.5-flash` (optimized for speed)
- **Cohere**
    - `command-r`
    - `command-r-plus`

### 🖥️ Local / Open-Source Models (via Ollama or HuggingFace)
- **Meta (LLaMA)**
    - `llama3:8b`
    - `llama3:70b`
- **Microsoft / Phi**
    - `phi3:mini` 
- **Mistral**
    - `mistral:7b-instruct`
    - `mixtral-8x7b-instruct`
- **Google**
    - `gemma:2b`
    - `gemma:7b`
