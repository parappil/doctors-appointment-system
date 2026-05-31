# Module C: Clinic & Provider Management

## Overview
Module C is designed to handle clinic and provider (doctor) management within the Doctor Appointment System. This module provides core functionality for managing clinics, doctor profiles, and their schedules.

## Features Implemented

### 1. Clinic Management
- **Create clinics** with name, address, phone, and email
- **View all clinics**
- **View individual clinic details**
- **Update clinic information**
- **Delete clinics**

### 2. Doctor Profile Management
- **Create doctor profiles** with personal and professional details
- **View all doctor profiles**
- **View individual doctor details**
- **Update doctor information**
- **Delete doctor profiles**
- **Email validation** to prevent duplicate entries

### 3. Schedule Management
- **Create and manage doctor schedules**
- **View schedules by doctor or clinic**
- **Update schedule availability and timing**
- **Delete schedules**

## Entity Structure

### Clinic
- `id` (Long): Unique identifier
- `name` (String): Clinic name
- `address` (String): Clinic address
- `phone` (String): Contact phone number
- `email` (String): Contact email
- `createdAt` (LocalDateTime): Creation timestamp
- `updatedAt` (LocalDateTime): Last update timestamp

### Doctor Profile
- `id` (Long): Unique identifier
- `firstName` (String): Doctor's first name
- `lastName` (String): Doctor's last name
- `email` (String): Doctor's email (unique)
- `phone` (String): Contact phone number
- `specialty` (String): Medical specialty
- `licenseNumber` (String): Professional license number
- `experienceYears` (Integer): Years of experience
- `bio` (String): Professional biography
- `createdAt` (LocalDateTime): Creation timestamp
- `updatedAt` (LocalDateTime): Last update timestamp

### Schedule
- `id` (Long): Unique identifier
- `doctor` (DoctorProfile): Reference to doctor
- `clinic` (Clinic): Reference to clinic
- `dayOfWeek` (Integer): Day of week (0-6)
- `startTime` (LocalTime): Start time
- `endTime` (LocalTime): End time
- `isAvailable` (Boolean): Availability status
- `createdAt` (LocalDateTime): Creation timestamp
- `updatedAt` (LocalDateTime): Last update timestamp

## API Endpoints

### Clinics
- `GET /api/clinics` - Get all clinics
- `GET /api/clinics/{id}` - Get clinic by ID
- `POST /api/clinics` - Create new clinic
- `PUT /api/clinics/{id}` - Update clinic
- `DELETE /api/clinics/{id}` - Delete clinic

### Doctors
- `GET /api/doctors` - Get all doctors
- `GET /api/doctors/{id}` - Get doctor by ID
- `POST /api/doctors` - Create new doctor
- `PUT /api/doctors/{id}` - Update doctor
- `DELETE /api/doctors/{id}` - Delete doctor

### Schedules
- `GET /api/schedules` - Get all schedules
- `GET /api/schedules/{id}` - Get schedule by ID
- `GET /api/schedules/doctor/{doctorId}` - Get schedules by doctor
- `GET /api/schedules/clinic/{clinicId}` - Get schedules by clinic
- `POST /api/schedules` - Create new schedule
- `PUT /api/schedules/{id}` - Update schedule
- `DELETE /api/schedules/{id}` - Delete schedule

## Implementation Details

### Service Layer
All services follow standard Spring Boot patterns:
- Repository pattern with JPA
- Data transfer objects (DTOs) for API communication
- Proper exception handling
- Validation for duplicate entries

### Security Considerations
- All endpoints are exposed with `@CrossOrigin("*")` for testing
- API calls will be secured in subsequent implementations using JWT tokens
- Data validation on all inputs

### Data Persistence
- Uses JPA with Spring Data REST for database operations
- Automatic timestamp handling for created and updated records
- Proper foreign key relationships between entities

## Deployment
This module uses a Spring Boot framework with Maven dependencies. The implementation is designed to be integrated into the multi-module application structure.

To use this module:
1. Add the required dependencies to the parent pom.xml
2. Ensure proper configuration in application.properties
3. Run the main application class with Spring Boot
4. The endpoints will be available at the configured base URL