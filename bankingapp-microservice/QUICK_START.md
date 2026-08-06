# Quick Start Guide - API Gateway & Microservices

## 🚀 Fastest Way to Run Everything

### Windows Users
```bash
cd d:\practice\Java\bankingapp-microservice
.\start-services.bat
```

### Linux/Mac Users
```bash
cd d:\practice\Java\bankingapp-microservice
chmod +x start-services.sh
./start-services.sh
```

### Docker Users
```bash
cd d:\practice\Java\bankingapp-microservice
docker-compose up --build
```

---

## 📍 Service Endpoints

Once services are running, access them through the **API Gateway**:

### Base Gateway URL
```
http://localhost:8000
```

### Account Service (via Gateway)
```
http://localhost:8000/api/accounts
```

### Transaction Service (via Gateway)
```
http://localhost:8000/api/transactions
```

### Notification Service (via Gateway)
```
http://localhost:8000/api/notifications
```

---

## ✅ Quick Health Checks

```bash
# Gateway Health
curl http://localhost:8000

# Check all services via gateway
curl http://localhost:8000/api/accounts/health
curl http://localhost:8000/api/transactions/health
curl http://localhost:8000/api/notifications/health
```

---

## 🧪 Quick Test Commands

### 1. Create an Account
```bash
curl -X POST http://localhost:8000/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountNumber": "ACC001",
    "customerName": "John Doe",
    "balance": 5000.0,
    "accountType": "Savings"
  }'
```

### 2. Get All Accounts
```bash
curl http://localhost:8000/api/accounts
```

### 3. Credit Money
```bash
curl -X POST "http://localhost:8000/api/transactions/credit/ACC001?amount=1000&description=Salary"
```

### 4. Debit Money
```bash
curl -X POST "http://localhost:8000/api/transactions/debit/ACC001?amount=500&description=ATM Withdrawal"
```

### 5. Get Transaction History
```bash
curl http://localhost:8000/api/transactions/history/ACC001
```

### 6. Send Notification
```bash
curl -X POST http://localhost:8000/api/notifications/send \
  -H "Content-Type: application/json" \
  -d '{
    "accountNumber": "ACC001",
    "customerEmail": "john@example.com",
    "transactionType": "DEBIT",
    "amount": 500.0,
    "description": "ATM Withdrawal"
  }'
```

---

## 🔌 Service Ports

| Service | Port | Route | Status |
|---------|------|-------|--------|
| **API Gateway** | 8000 | `/` | Entry point |
| Account Service | 8001 | `/api/accounts/**` | Routed via Gateway |
| Transaction Service | 8002 | `/api/transactions/**` | Routed via Gateway |
| Notification Service | 8003 | `/api/notifications/**` | Routed via Gateway |

---

## 📦 Project Structure

```
bankingapp-microservice/
├── api-gateway/              ← Main entry point for all requests
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
├── account-service/          ← Account CRUD operations
├── transaction-service/      ← Debit/Credit operations
├── notification-service/     ← Send alerts
├── pom.xml                   ← Parent POM
├── docker-compose.yml        ← Docker orchestration
├── start-services.bat        ← Windows startup script
├── start-services.sh         ← Linux/Mac startup script
├── README.md                 ← Full documentation
├── API_GATEWAY_DOCUMENTATION.md ← Detailed routing info
└── IMPLEMENTATION_SUMMARY.md ← What was created
```

---

## 🛠️ Manual Setup (Terminal per Service)

If batch/shell scripts don't work:

**Terminal 1:**
```bash
cd api-gateway
mvn spring-boot:run
```

**Terminal 2:**
```bash
cd account-service
mvn spring-boot:run
```

**Terminal 3:**
```bash
cd transaction-service
mvn spring-boot:run
```

**Terminal 4:**
```bash
cd notification-service
mvn spring-boot:run
```

Wait for all to show "Started" messages, then test.

---

## 🔄 Request Flow Example

```
Your Application
     ↓
POST http://localhost:8000/api/accounts
     ↓
API Gateway (Port 8000)
     ↓ (Routes to)
Account Service (Port 8001)
     ↓ (Processes & Returns)
API Gateway
     ↓ (Returns to)
Your Application
```

---

## 🐛 Troubleshooting

### Gateway not running?
- Check if port 8000 is in use
- Ensure Java 17+ is installed
- Check logs for errors

### Services not responding?
- Verify all 4 services are running
- Check if correct ports are available (8000-8003)
- Try accessing services directly at their ports

### Docker issues?
- Run `docker-compose down` to stop
- Run `docker system prune` to clean up
- Try `docker-compose up --build` again

### Port already in use?
- Find and kill the process using the port
- Or change ports in `application.properties`

---

## 📚 Documentation Files

- **README.md** - Full project documentation
- **API_GATEWAY_DOCUMENTATION.md** - Detailed routing architecture
- **IMPLEMENTATION_SUMMARY.md** - What was implemented
- **QUICK_START.md** - This file

---

## ✨ Key Points

✅ All requests go through **API Gateway (Port 8000)**  
✅ Gateway automatically routes to appropriate services  
✅ Services run independently on ports 8001-8003  
✅ Each service has built-in H2 database  
✅ All services include unit tests  
✅ Docker ready with docker-compose.yml  

**Start with the gateway first, services can be in any order!**

---

Last Updated: June 24, 2026
