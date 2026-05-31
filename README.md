# Doctor Appointment and AI Report-Insight System

## Project Overview

The Doctor Appointment and AI Report-Insight System is a comprehensive, multi-module Java-based platform designed to streamline healthcare appointment management and provide AI-powered insights for medical professionals. The system enables patients to book appointments, doctors to manage schedules, and provides intelligent analysis of patient data and appointment patterns.

## System Architecture

The system follows a modular Spring Boot architecture with separate modules for each core functionality:

```
Doctor Appointment System
├── admin/                # Core administrative functionalities
├── appointment/          # Appointment scheduling and management  
├── auth/                 # Authentication and authorization
├── clinic/               # Clinic management
├── consultation/         # Teleconsultation features
├── notification/         # Notification system
├── queue/                # Queue management
└── ai/                   # AI-powered insights and analytics
```

## Modules Description

### 1. Admin Module
Core administrative backend with REST APIs for managing:
- Doctors, clinics, users, appointments, and AI insights
- Dashboard functionality for system overview
- Complete CRUD operations for all entities

### 2. Appointment Module  
Handles appointment scheduling and management with:
- Patient appointment booking
- Reminder functionality
- Appointment status tracking
- Time slot management
- Doctor availability handling

### 3. Auth Module
User authentication and authorization:
- User registration and login
- JWT token management
- Role-based access control (ADMIN, DOCTOR, PATIENT, CLINIC_MANAGER)
- Session management

### 4. Clinic Module
Clinic management functionalities:
- Clinic information management
- Clinic staff management
- Operating hours tracking
- Facility management

### 5. Consultation Module
Teleconsultation and communication:
- Video consultation features
- Chat functionality
- Consultation notes
- Prescription management

### 6. Notification Module
Notification system:
- Email notifications
- SMS alerts
- Push notifications
- Appointment reminders

### 7. Queue Module
Queue management system:
- Patient waiting queues
- Queue status tracking
- Priority management
- Wait time estimation

### 8. AI Module
AI-powered insights and services:
- Appointment pattern analysis
- Patient behavior prediction
- Resource optimization recommendations
- System performance analytics
- AI-generated insights from consultation data

## Technology Stack

### Backend
- **Java 21** - Core programming language
- **Spring Boot 3.x** - Application framework
- **Spring Data JPA with Hibernate** - ORM and persistence
- **MySQL** - Production database
- **H2** - Development database
- **JWT** - Authentication and authorization
- **Maven** - Dependency management

### AI Integration
- **OpenAI API** - For generating insights and analysis
- **GPT-3.5-turbo model** - AI model for natural language processing

### Frontend (Implied)
- RESTful APIs with JSON responses
- Cross-origin resource sharing for testing

## Setup and Installation

### Prerequisites
- Java 21+
- Maven 3.6+
- MySQL or H2 database
- OpenAI API key (for AI features)

### Local Development Setup

1. **Clone the repository**
```bash
git clone <repository-url>
cd DOCTORS-APPOINTMENT-SYSTEM
```

2. **Build the project**
```bash
./build.sh
```

3. **Database Configuration**
   - Configure database connections in `application.properties` or environment variables
   - Create necessary databases (admin, appointment, auth, etc.)

4. **Environment Variables**
```bash
export OPENAI_API_KEY=your_openai_api_key_here
```

5. **Run the application**
```bash
cd src
java -jar doctor-appointment-system-1.0.0.jar
```

## API Documentation

### Base URL
All APIs are accessible at `/api/{module}/{endpoint}`

### Appointment Module Endpoints
```
POST   /api/appointments              - Create new appointment
PUT    /api/appointments/{id}         - Reschedule appointment
DELETE /api/appointments/{id}         - Cancel appointment
GET    /api/appointments/doctor/{id}  - Get doctor appointments
GET    /api/appointments/patient/{id} - Get patient appointments
GET    /api/appointments/available-slots/{doctorId} - Get available slots
```

### Consultation Module Endpoints
```
POST   /api/consultations                    - Create new consultation
GET    /api/consultations/appointment/{id}   - Get consultation by appointment
GET    /api/consultations                    - Get all consultations
GET    /api/consultations/{id}/insights      - Get AI insights for consultation
POST   /api/consultations/{id}/insights/generate - Generate AI insights
POST   /api/consultations/{id}/insights/generate-from-notes - Generate insights from notes
```

### AI Module Endpoints
```
POST   /api/ai/insights/generate           - Generate AI insights
GET    /api/ai/insights/{id}              - Get specific AI insight
GET    /api/ai/insights                   - Get all AI insights
```

## Deployment Guidelines

### Docker Deployment
The system can be containerized for easy deployment:

1. **Build Docker images**
```bash
docker build -t doctor-appointment-admin .
docker build -t doctor-appointment-appointment .
```

2. **Run with Docker Compose**
```yaml
version: '3.8'
services:
  database:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: doctor_appointment
    ports:
      - "3306:3306"
    
  admin-module:
    image: doctor-appointment-admin
    depends_on:
      - database
    environment:
      OPENAI_API_KEY: ${OPENAI_API_KEY}
    ports:
      - "8080:8080"
```

### Production Deployment
1. Configure production-specific properties
2. Set up SSL certificates
3. Configure load balancers
4. Implement proper logging and monitoring
5. Set up database connection pooling

## Testing

### Unit Tests
All modules include comprehensive unit tests:

```bash
# Run all tests
mvn test

# Run specific module tests
mvn test -pl appointment
```

### Integration Tests
- Database integration tests
- API endpoint testing
- AI service integration testing

## Security Considerations

- All endpoints are protected by authentication
- Role-based access control (ADMIN, DOCTOR, PATIENT, CLINIC_MANAGER)
- Input validation and sanitization
- Proper HTTP status codes for error conditions
- JWT token-based authentication
- Secure database connections

## Future Enhancements

1. Add more sophisticated AI analytics and predictive models
2. Implement full authentication and authorization system
3. Add monitoring and logging capabilities  
4. Implement more comprehensive appointment scheduling features
5. Add audit trails and compliance features
6. Add support for multiple languages
7. Implement mobile app integrations
8. Add more comprehensive user roles and permissions
9. Improve scalability and performance optimizations
10. Add real-time features and WebSocket communication

## Project Structure

The project is organized as a multi-module Maven structure:
- `admin/` - Admin module with REST APIs
- `appointment/` - Appointment scheduling functionality  
- `auth/` - Authentication and authorization
- `clinic/` - Clinic management module
- `consultation/` - Teleconsultation features
- `notification/` - Notification system
- `queue/` - Queue management system
- `ai/` - AI-powered insights and analytics
- `src/` - Main application entry point

### Module Dependencies

The modules have the following dependencies:
- `appointment` depends on `auth` for authentication
- `consultation` depends on `appointment` and `ai` for insights 
- `ai` depends on `consultation` for data processing
- `admin` aggregates functionality from all other modules  
- All modules are integrated through Spring Boot's component scanning

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License.

## Contact

For questions or support, please contact [Your Contact Information]
