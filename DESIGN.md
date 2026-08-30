# Task Management System - Design Documentation

## High-Level Design (HLD)

### System Overview

The Task Management System is a production-grade backend application designed to manage tasks, projects, and team collaboration. It follows a layered architecture pattern with clear separation of concerns.

### Architecture Layers

```
┌─────────────────────────────────────────────────────────────┐
│                   REST API Controllers                       │
│   (AuthController, TeamController, ProjectController, etc.)  │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                   Business Logic Layer                       │
│   (Services, Mappers, Validation, Exception Handling)        │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                   Data Access Layer                          │
│   (Repositories, JPA Specifications, Query Methods)          │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                   Database Layer                             │
│   (PostgreSQL, Tables, Indexes, Foreign Keys)                │
└─────────────────────────────────────────────────────────────┘
```

### Key Components

#### 1. Security Layer
- **JWT Provider**: Generates and validates JWT tokens
- **JWT Filter**: Intercepts requests and validates tokens
- **UserDetailsService**: Loads user details from database
- **Security Configuration**: Spring Security setup with role-based access control

#### 2. Service Layer
- **AuthService**: User registration, login, token management
- **TeamService**: Team and member management
- **ProjectService**: Project lifecycle management
- **TaskService**: Task management with advanced search
- **CommentService**: Task comments
- **AttachmentService**: File upload and management
- **NotificationService**: User notifications
- **AIService**: AI-powered task generation

#### 3. Repository Layer
- **JpaRepository**: Standard CRUD operations
- **JpaSpecificationExecutor**: Advanced search and filtering
- **Query Methods**: Custom JPQL queries
- **Specifications**: Complex query building

#### 4. Entity Models
- **User**: User account with authentication
- **Team**: Team information and hierarchy
- **Project**: Project tracking and management
- **Task**: Task details and tracking
- **Comment**: Task discussions
- **Attachment**: File storage
- **Notification**: Real-time notifications

---

## Low-Level Design (LLD)

### Database Schema

#### Users Table
```sql
CREATE TABLE users (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  phone VARCHAR(20),
  profile_image TEXT,
  role VARCHAR(50) NOT NULL,
  is_active BOOLEAN DEFAULT true,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Refresh Tokens Table
```sql
CREATE TABLE refresh_tokens (
  id BIGSERIAL PRIMARY KEY,
  token TEXT UNIQUE NOT NULL,
  user_id BIGINT NOT NULL REFERENCES users(id),
  expiry_date TIMESTAMP NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Teams Table
```sql
CREATE TABLE teams (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  description TEXT,
  owner_id BIGINT NOT NULL REFERENCES users(id),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Team Members Table
```sql
CREATE TABLE team_members (
  id BIGSERIAL PRIMARY KEY,
  team_id BIGINT NOT NULL REFERENCES teams(id),
  user_id BIGINT NOT NULL REFERENCES users(id),
  role VARCHAR(50) NOT NULL,
  joined_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  UNIQUE(team_id, user_id)
);
```

#### Projects Table
```sql
CREATE TABLE projects (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  description TEXT,
  team_id BIGINT NOT NULL REFERENCES teams(id),
  start_date DATE,
  end_date DATE,
  status VARCHAR(50) DEFAULT 'PLANNED',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Tasks Table
```sql
CREATE TABLE tasks (
  id BIGSERIAL PRIMARY KEY,
  title VARCHAR(200) NOT NULL,
  description TEXT,
  status VARCHAR(50) DEFAULT 'OPEN',
  priority VARCHAR(50) DEFAULT 'MEDIUM',
  due_date DATE,
  assigned_by_id BIGINT REFERENCES users(id),
  assigned_to_id BIGINT REFERENCES users(id),
  project_id BIGINT NOT NULL REFERENCES projects(id),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Comments Table
```sql
CREATE TABLE comments (
  id BIGSERIAL PRIMARY KEY,
  task_id BIGINT NOT NULL REFERENCES tasks(id),
  author_id BIGINT NOT NULL REFERENCES users(id),
  message TEXT NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Attachments Table
```sql
CREATE TABLE attachments (
  id BIGSERIAL PRIMARY KEY,
  task_id BIGINT NOT NULL REFERENCES tasks(id),
  uploaded_by_id BIGINT NOT NULL REFERENCES users(id),
  file_name VARCHAR(255) NOT NULL,
  file_path TEXT NOT NULL,
  file_size BIGINT NOT NULL,
  uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Notifications Table
```sql
CREATE TABLE notifications (
  id BIGSERIAL PRIMARY KEY,
  recipient_id BIGINT NOT NULL REFERENCES users(id),
  message TEXT NOT NULL,
  type VARCHAR(50) NOT NULL,
  is_read BOOLEAN DEFAULT false,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Entity-Relationship Diagram (Conceptual)

```
┌─────────────┐         ┌──────────────┐
│    User     │         │  RefreshToken│
│             │◄────────┤              │
│  id (PK)    │         │  id (PK)     │
│  name       │         │  user_id (FK)│
│  email      │         └──────────────┘
│  password   │
│  role       │
└──────┬──────┘
       │
       │                ┌──────────────┐
       ├────1──────────►│    Team      │
       │                │              │
       │ (owner)        │  id (PK)     │
       │                │  owner_id(FK)│
       │                └──────┬───────┘
       │                       │
       │    ┌──────────────────┤
       │    │                  │
       │    │                  1
       │    │        ┌─────────────────┐
       │    │        │  TeamMember     │
       │    │        │                 │
       │    │        │  team_id (FK)   │
       │    └────────┤  user_id (FK)   │
       │             └────────┬────────┘
       │                      │
       │                      │
       │         ┌────────────┴───────────┐
       │         │                        │
       │         1                        1
       │    ┌────────────┐         ┌──────────────┐
       │    │  Project   │         │     Task     │
       │    │            │         │              │
       │    │  team_id(FK)         │  project_id(FK)
       │    └────────────┘         │  assigned_to_id(FK)
       │                           │  assigned_by_id(FK)
       │                           └────────┬────────┘
       │                                    │
       │            ┌───────────────────────┼─────────────────┐
       │            │                       │                 │
       │            1                       1                 1
       │    ┌──────────────┐        ┌──────────────┐  ┌──────────────┐
       │    │  Comment     │        │ Attachment   │  │Notification  │
       │    │              │        │              │  │              │
       │    │  task_id(FK) │        │  task_id(FK) │  │recipient_id(FK)
       │    │  author_id(FK)         │uploaded_by(FK)  │              │
       │    └──────────────┘        └──────────────┘  └──────────────┘
       │
       └─────────────────────────────────────────────────────────►
```

### API Endpoint Design

#### Authentication Flow
1. User registers → User created in database
2. User logs in → JWT token generated
3. User makes request → Token validated by JWT Filter
4. Token expires → User uses refresh token
5. User logs out → Refresh token invalidated

#### Search and Filtering
Tasks support multi-criteria search:
- Keyword (title, description)
- Status filtering
- Priority filtering
- Date range filtering
- Team/Project filtering
- Assignee filtering

Implementation uses JPA Specifications for dynamic query building.

---

## Architecture Decisions

### 1. JWT for Stateless Authentication
- **Reason**: Scalability without session state
- **Implementation**: Access + Refresh token pattern

### 2. DTOs for API Contracts
- **Reason**: Separation between entity and API models
- **Implementation**: MapStruct for automatic mapping

### 3. Service Layer Abstraction
- **Reason**: Testability and business logic isolation
- **Implementation**: Interface-based services

### 4. JPA Specifications for Queries
- **Reason**: Type-safe, composable queries
- **Implementation**: Dynamic query building for search

### 5. Global Exception Handling
- **Reason**: Consistent error responses
- **Implementation**: @RestControllerAdvice with handlers

---

## Performance Considerations

1. **Database Indexing**
   - Indexes on frequently queried columns
   - Foreign key columns indexed
   - Email field uniquely indexed

2. **Query Optimization**
   - Fetch joins to prevent N+1 queries
   - Pagination for list endpoints
   - JPA Specifications for efficient filtering

3. **Caching Strategy**
   - User details cached by UserDetailsService
   - Potential Redis caching for notifications

4. **Connection Pooling**
   - HikariCP for database connections
   - Configured maximum pool size

---

## Security Considerations

1. **Password Security**
   - BCrypt hashing with 10 rounds
   - Never stored in plaintext

2. **JWT Security**
   - Strong secret key (256+ bits)
   - Token expiration settings
   - Refresh token rotation

3. **Input Validation**
   - Jakarta Validation annotations
   - Server-side validation for all inputs

4. **Authorization**
   - Role-based access control
   - Method-level security annotations

5. **Data Protection**
   - HTTPS in production
   - SQL injection prevention via JPA
   - CORS configuration

---

## Scalability Considerations

1. **Stateless Design**: Can run multiple instances
2. **Database**: PostgreSQL for reliable persistence
3. **Caching**: Redis integration ready
4. **Message Queue**: Ready for async processing
5. **Microservices**: Can be split into services
