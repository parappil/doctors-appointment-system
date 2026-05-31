# Doctor Appointment System - Module Summary

This document provides an overview of the Doctor Appointment System modules.

## Overview

The Doctor Appointment System is a comprehensive platform for managing doctor appointments, clinics, users, and related services. It includes modules for administrative functions, AI insights, and real-time operations.

## Modules

### 1. Admin Module (`/admin`)
The core administrative module with REST APIs for:
- Doctor management
- Clinic management
- User management
- Appointment scheduling
- AI insights and analytics
- Dashboard views

### 2. Appointment Module (`/appointment`)
Handles appointment scheduling and management with:
- Patient appointment booking
- Reminder functionality
- Appointment status tracking
- Time slot management

### 3. Auth Module (`/auth`)
User authentication and authorization:
- User registration and login
- JWT token management
- Role-based access control
- Session management

### 4. Clinic Module (`/clinic`)
Clinic management functionalities:
- Clinic information management
- Clinic staff management
- Operating hours tracking
- Facility management

### 5. Consultation Module (`/consultation`)
Teleconsultation and communication:
- Video consultation features
- Chat functionality
- Consultation notes
- Prescription management

### 6. Notification Module (`/notification`)
Notification system:
- Email notifications
- SMS alerts
- Push notifications
- Appointment reminders

### 7. Queue Module (`/queue`)
Queue management system:
- Patient waiting queues
- Queue status tracking
- Priority management
- Wait time estimation

### 8. AI Module (`/ai`)
AI-powered insights and services:
- Appointment pattern analysis
- Patient behavior prediction
- Resource optimization recommendations
- System performance analytics

## Technical Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- MySQL for production, H2 for development
- JWT for authentication
- RESTful APIs

## API Endpoints Overview

All modules follow a consistent naming convention with `/api/module-name/` base paths.

## Getting Started

1. Clone the repository
2. Run `./build.sh` to build all modules
3. Start each module separately or use a container orchestration tool
4. Access the H2 console for database management at `http://localhost:8081/h2-console`