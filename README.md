# Task Management System - Production-Grade Backend

A comprehensive, production-ready Task Tracking & Team Collaboration Backend System similar to Jira, Trello, Asana, or ClickUp.

## Features

- **User Authentication & Authorization**
  - JWT-based authentication with refresh tokens
  - Role based access control (ADMIN, MANAGER, MEMBER)
  - Secure password hashing with BCrypt

- **Team Management**
  - Create and manage teams
  - Invite members and manage roles
  - Team-based project organization

- **Project Management**
  - Create projects within teams
  - Track project status (PLANNED, ACTIVE, COMPLETED, ARCHIVED)
  - Set project timelines

- **Task Management**
  - Create and assign tasks
  - Priority levels (LOW, MEDIUM, HIGH, CRITICAL)
  - Task status tracking (OPEN, IN_PROGRESS, COMPLETED, BLOCKED)
  - Advanced search and filtering

- **Collaboration Features**
  - Comments on tasks
  - File attachments (PDF, DOCX, PNG, JPG, ZIP)
  - Real-time notifications via WebSocket
  - Activity tracking

- **AI Integration**
  - AI-powered task description generation
  - OpenAI integration ready

- **Real-Time Features**
  - WebSocket/STOMP for real-time updates
  - Instant notifications

## Architecture

```
Task Management System
├── Controller Layer (REST APIs)
├── Service Layer (Business Logic)
├── Repository Layer (Data Access)
└── Entity Layer (Database Models)
```

### Design Patterns
- Clean Architecture
- SOLID Principles
- Layered Architecture
- Repository Pattern
- Mapper Pattern (MapStruct)
- DTO Pattern

## Tech Stack

- **Backend**: Java 17, Spring Boot 3.x
- **Database**: PostgreSQL
- **Authentication**: JWT (JSON Web Tokens)
- **Security**: Spring Security, BCrypt
- **ORM**: Hibernate, Spring Data JPA
- **Real-Time**: WebSocket, STOMP
- **AI**: Spring AI, OpenAI
- **Testing**: JUnit 5, Mockito
- **Documentation**: Swagger/OpenAPI
- **Containerization**: Docker, Docker Compose
- **Build Tool**: Maven

## Prerequisites

- Java 17 or higher
- Maven 3.8+
- PostgreSQL 12+
- Docker & Docker Compose (optional)

## Installation & Setup

### Local Development

#### 1. Clone the repository
```bash
git clone https://github.com/yourusername/task-management-system.git
cd task-management-system
```

#### 2. Configure PostgreSQL
```bash
# Create database
createdb task_db

# Or use Docker
docker run --name postgres -e POSTGRES_DB=task_db -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:15-alpine
```

#### 3. Update application.yml
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/task_db
    username: postgres
    password: postgres
```

#### 4. Update JWT Secret
Update the `jwt.secret` in `application.yml` with a secure key (minimum 256 bits).

#### 5. Build the application
```bash
mvn clean install
```

#### 6. Run the application
```bash
mvn spring-boot:run
```

The application will start at `http://localhost:8080`

### Docker Setup

#### 1. Build Docker image
```bash
docker build -t task-management-system:latest .
```

#### 2. Run with Docker Compose
```bash
docker-compose up -d
```

#### 3. Access the application
- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- PostgreSQL: `localhost:5432`

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login user
- `POST /api/auth/refresh-token` - Refresh access token
- `POST /api/auth/logout` - Logout user
- `PUT /api/auth/change-password` - Change password
- `GET /api/auth/me` - Get current user profile
- `PUT /api/auth/me` - Update user profile

### Teams
- `POST /api/teams` - Create team
- `GET /api/teams` - Get user teams
- `GET /api/teams/{id}` - Get team details
- `PUT /api/teams/{id}` - Update team
- `DELETE /api/teams/{id}` - Delete team
- `POST /api/teams/{id}/invite` - Invite member
- `DELETE /api/teams/{teamId}/members/{userId}` - Remove member

### Projects
- `POST /api/projects` - Create project
- `GET /api/projects` - Get all projects
- `GET /api/projects/{id}` - Get project details
- `PUT /api/projects/{id}` - Update project
- `DELETE /api/projects/{id}` - Delete project
- `GET /api/projects/team/{teamId}` - Get projects by team

### Tasks
- `POST /api/tasks` - Create task
- `GET /api/tasks/{id}` - Get task details
- `PUT /api/tasks/{id}` - Update task
- `DELETE /api/tasks/{id}` - Delete task
- `PATCH /api/tasks/{id}/assign/{assigneeId}` - Assign task
- `PATCH /api/tasks/{id}/status/{status}` - Change status
- `GET /api/tasks/search` - Search and filter tasks
- `GET /api/tasks/assigned` - Get assigned tasks
- `GET /api/tasks/project/{projectId}` - Get project tasks

### Comments
- `POST /api/tasks/{taskId}/comments` - Add comment
- `GET /api/tasks/{taskId}/comments` - Get comments
- `DELETE /api/tasks/{taskId}/comments/{commentId}` - Delete comment

### Attachments
- `POST /api/tasks/{taskId}/attachments` - Upload file
- `GET /api/tasks/{taskId}/attachments` - Get attachments
- `GET /api/tasks/{taskId}/attachments/{attachmentId}/download` - Download file
- `DELETE /api/tasks/{taskId}/attachments/{attachmentId}` - Delete attachment

### Notifications
- `GET /api/notifications` - Get notifications
- `GET /api/notifications/unread-count` - Get unread count
- `PATCH /api/notifications/{id}/read` - Mark as read
- `PATCH /api/notifications/mark-all-read` - Mark all as read
- `DELETE /api/notifications/{id}` - Delete notification

### AI
- `POST /api/ai/generate-description` - Generate task description

## API Documentation

Swagger UI is available at: `http://localhost:8080/swagger-ui.html`

## Authentication

All protected endpoints require a JWT token in the Authorization header:

```
Authorization: Bearer <your_jwt_token>
```

## Testing

### Run Tests
```bash
mvn test
```

### Run Tests with Coverage
```bash
mvn clean test jacoco:report
```

Coverage report: `target/site/jacoco/index.html`

## Project Structure

```
src/main/java/com/taskmanager/
├── config/              # Configuration classes
├── controller/          # REST Controllers
├── dto/
│   ├── request/        # Request DTOs
│   └── response/       # Response DTOs
├── entity/             # JPA Entities
├── exception/          # Custom Exceptions
├── repository/         # Data Access Layer
│   └── specification/  # JPA Specifications
├── security/           # Security configuration
│   ├── filter/         # JWT Filter
│   ├── jwt/            # JWT Provider
│   └── service/        # UserDetailsService
├── service/            # Business Logic
│   ├── impl/           # Service Implementations
│   └── mapper/         # MapStruct Mappers
└── util/               # Utility Classes
```

## Database Schema

### Tables
- `users` - User accounts
- `roles` - User roles
- `refresh_tokens` - JWT refresh tokens
- `teams` - Team information
- `team_members` - Team membership
- `projects` - Project information
- `tasks` - Task information
- `comments` - Task comments
- `attachments` - File attachments
- `notifications` - User notifications

## Security Considerations

1. **JWT Secret**: Change the default JWT secret in production
2. **HTTPS**: Always use HTTPS in production
3. **CORS**: Configure CORS appropriately
4. **SQL Injection**: Protected using JPA/Hibernate
5. **Password Hashing**: BCrypt password encoder
6. **Rate Limiting**: Consider implementing in production
7. **Input Validation**: All inputs validated using Jakarta Validation

## Performance Optimization

1. **Connection Pooling**: HikariCP configured
2. **Query Optimization**: Using JPA Specifications for complex queries
3. **Indexing**: Database indexes on frequently queried columns
4. **Caching**: Redis integration ready
5. **Pagination**: Implemented for list endpoints

## Deployment

### Docker
```bash
docker-compose -f docker-compose.yml up -d
```

### Kubernetes (Sample)
```yaml
# Update with your registry and configurations
kubectl apply -f deployment.yaml
```

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support, email support@taskmanagement.com or open an issue in the repository.

## Roadmap

- [ ] Advanced caching with Redis
- [ ] GraphQL API
- [ ] Mobile app integration
- [ ] Advanced reporting and analytics
- [ ] Custom workflow automation
- [ ] Integration with third-party tools
- [ ] Machine learning for task prediction

## Authors

Task Management Team

## Acknowledgments

- Spring Boot Framework
- PostgreSQL Community
- OpenAI for AI integration capabilities


## Submission
Project submitted for review.

