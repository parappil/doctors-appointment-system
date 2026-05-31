# Admin Module

This module contains the administrative functionality for the Doctor Appointment System.

## Features

- Doctor management
- Clinic management
- User management
- Appointment management
- AI Insights and Analytics

## API Endpoints

### Dashboard
- `GET /api/admin/dashboard` - Get system dashboard overview

### Doctors
- `GET /api/admin/doctors` - Get all doctors
- `GET /api/admin/doctors/{id}` - Get doctor by ID
- `POST /api/admin/doctors` - Create new doctor
- `PUT /api/admin/doctors/{id}` - Update doctor
- `DELETE /api/admin/doctors/{id}` - Delete doctor
- `GET /api/admin/doctors/specialization/{specialization}` - Get doctors by specialization

### Clinics
- `GET /api/admin/clinics` - Get all clinics
- `GET /api/admin/clinics/{id}` - Get clinic by ID
- `POST /api/admin/clinics` - Create new clinic
- `PUT /api/admin/clinics/{id}` - Update clinic
- `DELETE /api/admin/clinics/{id}` - Delete clinic

### Users
- `GET /api/admin/users` - Get all users
- `GET /api/admin/users/{id}` - Get user by ID
- `POST /api/admin/users` - Create new user
- `PUT /api/admin/users/{id}` - Update user
- `DELETE /api/admin/users/{id}` - Delete user
- `GET /api/admin/users/username/{username}` - Get user by username
- `GET /api/admin/users/email/{email}` - Get user by email

### Appointments
- `GET /api/admin/appointments` - Get all appointments
- `GET /api/admin/appointments/{id}` - Get appointment by ID
- `POST /api/admin/appointments` - Create new appointment
- `PUT /api/admin/appointments/{id}` - Update appointment
- `DELETE /api/admin/appointments/{id}` - Delete appointment
- `GET /api/admin/appointments/date-range` - Get appointments by date range

### AI Insights
- `GET /api/admin/ai-insights` - Get all AI insights
- `GET /api/admin/ai-insights/{id}` - Get AI insight by ID
- `POST /api/admin/ai-insights` - Create new AI insight
- `PUT /api/admin/ai-insights/{id}` - Update AI insight
- `DELETE /api/admin/ai-insights/{id}` - Delete AI insight
- `GET /api/admin/ai-insights/active` - Get active AI insights
- `GET /api/admin/ai-insights/category/{category}` - Get AI insights by category

## Database

Uses H2 in-memory database for development and MySQL for production.

## Getting Started

1. Ensure Java 17+ is installed
2. Run `mvn spring-boot:run` to start the application
3. Access the H2 console at `http://localhost:8081/h2-console`