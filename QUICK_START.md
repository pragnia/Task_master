# Task Management System - Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Prerequisites
- Java 17 or higher
- Maven 3.8 or higher
- PostgreSQL 12 or higher
- Git

### Option 1: Local Development Setup

#### Step 1: Prepare PostgreSQL
```bash
# Start PostgreSQL (if using Docker)
docker run --name postgres-taskmanager \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=task_db \
  -p 5432:5432 \
  -d postgres:15-alpine

# Or use your existing PostgreSQL installation
# Create database: CREATE DATABASE task_db;
```

#### Step 2: Configure Application
```bash
# Copy environment template
cp .env.example .env

# Edit .env with your database credentials
# Set JWT_SECRET to a strong random value
```

#### Step 3: Build and Run
```bash
# Clean and build
mvn clean install

# Run the application
mvn spring-boot:run

# Application starts at http://localhost:8080/api
```

#### Step 4: Access API Documentation
- Open browser: `http://localhost:8080/swagger-ui.html`
- View full API: `http://localhost:8080/api-docs`

---

### Option 2: Docker Deployment (Recommended)

#### Step 1: Build and Deploy
```bash
# Clone the project
cd task_master

# Build Maven package
mvn clean package -DskipTests

# Start with Docker Compose
docker-compose up -d

# Wait for services to start (30 seconds)
docker-compose logs -f
```

#### Step 2: Verify Services
```bash
# Check if API is running
curl http://localhost:8080/api/health

# View PostgreSQL logs
docker-compose logs postgres

# View application logs
docker-compose logs task-management-app
```

#### Step 3: Initialize Database (first time only)
```bash
# Connect to PostgreSQL
docker-compose exec postgres psql -U postgres -d task_db

# Run initialization script
\i /docker-entrypoint-initdb.d/init_database.sql

# Exit
\q
```

---

## 🔐 First Steps: Authentication

### 1. Register a New User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phone": "1234567890"
  }'
```

**Response:**
```json
{
  "success": true,
  "data": {
    "accessToken": "eyJhbGc...",
    "refreshToken": "eyJhbGc...",
    "tokenType": "Bearer",
    "expiresIn": 3600000
  }
}
```

### 2. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

### 3. Get Current User
```bash
curl -X GET http://localhost:8080/api/auth/me \
  -H "Authorization: Bearer YOUR_ACCESS_TOKEN"
```

---

## 📋 Common Operations

### Create a Team
```bash
curl -X POST http://localhost:8080/api/teams \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Development Team",
    "description": "Main development team"
  }'
```

### Create a Project
```bash
curl -X POST http://localhost:8080/api/projects \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Q1 2024 Project",
    "description": "First quarter initiatives",
    "teamId": 1,
    "startDate": "2024-01-01",
    "endDate": "2024-03-31"
  }'
```

### Create a Task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Implement authentication",
    "description": "Setup JWT authentication",
    "projectId": 1,
    "priority": "HIGH",
    "dueDate": "2024-02-15"
  }'
```

### Search Tasks
```bash
curl -X GET "http://localhost:8080/api/tasks/search?status=OPEN&priority=HIGH&page=0&size=20" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

---

## 🧪 Testing with Postman

### Step 1: Import Collection
1. Open Postman
2. Click "Import"
3. Select `TaskManagementSystem.postman_collection.json`
4. Click "Import"

### Step 2: Configure Environment
1. Click "Environments"
2. Create new environment
3. Set variables:
   - `baseUrl`: `http://localhost:8080/api`
   - `accessToken`: (left empty, auto-filled after login)

### Step 3: Test Endpoints
- Use "Login" endpoint first to get tokens
- Tokens are automatically saved to environment
- All subsequent requests use the saved token

---

## 📊 Useful Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/register` | Create new user |
| POST | `/auth/login` | Authenticate user |
| GET | `/auth/me` | Get current user |
| POST | `/teams` | Create team |
| GET | `/teams` | List user's teams |
| POST | `/projects` | Create project |
| GET | `/projects` | List all projects |
| POST | `/tasks` | Create task |
| GET | `/tasks/search` | Search tasks (advanced) |
| GET | `/tasks/{id}` | Get task details |
| PUT | `/tasks/{id}` | Update task |
| POST | `/tasks/{id}/comments` | Add comment |
| POST | `/tasks/{id}/attachments` | Upload file |
| GET | `/notifications` | List notifications |

---

## 🐛 Troubleshooting

### Issue: Database Connection Failed
```
Check if PostgreSQL is running:
- Local: verify connection string in application.yml
- Docker: docker-compose logs postgres
- Verify credentials in .env file
```

### Issue: Port 8080 Already in Use
```bash
# Change port in application.yml
server:
  port: 8081  # Change to different port
```

### Issue: JWT Token Expired
```bash
# Use refresh token to get new access token
curl -X POST http://localhost:8080/api/auth/refresh-token \
  -H "Content-Type: application/json" \
  -d '{
    "refreshToken": "YOUR_REFRESH_TOKEN"
  }'
```

### Issue: File Upload Failed
```
Check upload directory:
- Ensure uploads/ directory exists
- Verify write permissions: chmod 755 uploads/
- Check file size (max 50MB)
- Check file type (pdf, docx, png, jpg, jpeg, zip)
```

---

## 📚 Documentation

- **API Docs**: `/api/v3/api-docs` (JSON)
- **Swagger UI**: `/swagger-ui.html`
- **README**: See README.md for detailed setup
- **Design**: See DESIGN.md for architecture
- **Summary**: See IMPLEMENTATION_SUMMARY.md for complete overview

---

## 🔧 Configuration Reference

### Database
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/task_db
    username: postgres
    password: postgres
```

### JWT
```yaml
jwt:
  secret: your-256-bit-secret-key-here
  expiration: 3600000  # 1 hour
  refresh-expiration: 604800000  # 7 days
```

### File Upload
```yaml
file:
  upload:
    path: uploads/
    max-size: 52428800  # 50MB
```

---

## 🚀 Development Tips

### Enable Debug Logging
```yaml
logging:
  level:
    com.taskmanager: DEBUG
    org.hibernate: DEBUG
```

### Run Tests
```bash
# Unit tests
mvn test

# Integration tests
mvn test -Dgroups=integration

# With coverage report
mvn clean test jacoco:report
# Report: target/site/jacoco/index.html
```

### View H2 Database Console (Testing)
```
Application: http://localhost:8080/api/h2-console
JDBC URL: jdbc:h2:mem:testdb
```

---

## 📞 Support

For issues or questions:
1. Check logs: `docker-compose logs -f`
2. Verify configuration in `.env`
3. Ensure all services are running: `docker-compose ps`
4. Review API documentation at Swagger UI
5. Check database connectivity

---

## 🎯 Next Steps

1. ✅ Setup and deploy the application
2. ✅ Create your first user account
3. ✅ Create a team and invite members
4. ✅ Create projects and tasks
5. ✅ Explore advanced search features
6. ✅ Upload attachments to tasks
7. ✅ Add team members and assign tasks
8. ✅ Use Postman for testing all APIs

Happy coding! 🎉
