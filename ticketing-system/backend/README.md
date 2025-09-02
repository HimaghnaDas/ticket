# Ticketing System Backend

Spring Boot backend application for the ticketing system.

## Setup

1. **Prerequisites**
   - Java 17+
   - Maven 3.8+
   - PostgreSQL 13+

2. **Database Setup**
   ```sql
   CREATE DATABASE ticketing_db;
   CREATE USER ticketuser WITH ENCRYPTED PASSWORD 'ticketpass';
   GRANT ALL PRIVILEGES ON DATABASE ticketing_db TO ticketuser;
   ```

3. **Run Application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access**
   - API: http://localhost:8080
   - Swagger UI: http://localhost:8080/swagger-ui.html

## Environment Variables

- `DB_USERNAME` - Database username (default: ticketuser)
- `DB_PASSWORD` - Database password (default: ticketpass)
- `JWT_SECRET` - JWT secret key (minimum 512-bit)

## Default Accounts

- Admin: admin@ticketsystem.com / password
- Agent: agent1@ticketsystem.com / password
- User: user1@example.com / password
