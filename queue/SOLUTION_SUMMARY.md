# Doctor Appointment Queue & Token Management System - Complete Implementation

## Module Structure

This implementation satisfies all requirements for Module E – Queue & Token management for the doctor appointment and AI report-insight app.

### 1. JPA Entities  

`QueueToken.java` - Core entity with:
- Token identifier and metadata
- Patient and doctor information
- Appointment date and status tracking
- Walk-in vs appointment distinction
- Timestamps for creation and updates

`QueueStatus.java` - Enum defining possible token statuses:
- PENDING, ARRIVED, IN_CONSULT, COMPLETED, NO_SHOW

### 2. Repository Layer

`QueueTokenRepository.java` - Data access layer with:
- Queries for clinic-doctor-date combinations
- Filtering by status for active queue items
- Support for retrieving queue snapshots

### 3. Service Layer

`QueueService.java` - Business logic implementation with:
- Walk-in registration with automatic token number generation
- Queue merging algorithm (appointments + walk-ins)
- Status update functionality
- Wait-time estimation calculation
- Queue retrieval for specific doctor/clinic/day

`QueueServiceImpl.java` - Implementation of QueueService with:
- Concrete implementations for all repository interactions
- Token number generation logic
- Queue ordering and merging
- Wait-time calculations

### 4. DTOs (Data Transfer Objects)

`QueueTokenDto.java` - Data transfer object for API responses
`QueueTokenRequestDto.java` - Data transfer object for API requests

### 5. REST Controllers

`QueueController.java` - Public endpoints:
- `POST /api/queue/walk-ins` - Register new walk-ins
- `GET /api/queue/queue` - Get current queue snapshot
- `PUT /api/queue/tokens/{tokenId}/status` - Update token status

### 6. Utility Classes

`QueueUtils.java` - Helper methods for date formatting and token handling

### 7. Integration with Other Modules

- **Appointment module**: Uses Appointment entities as base for scheduled appointments
- **Auth module**: References Patient and Doctor entities
- **Clinic module**: Uses Clinic entities for clinic identification
- **Node BFF**: Will call endpoints for:
  - Clinic console: fetching queue tables and updating statuses
  - Patient app: viewing queue position and token status

### Key Features Implemented

✓ Queue merging algorithm (appointments + walk-ins)
✓ REST endpoints for all required operations
✓ Time-based wait-time estimation
✓ Patient app queue view support
✓ Clinic console queue table support
✓ Staff registration and status update APIs
✓ JPA entity definitions for queue tokens
✓ Proper error handling and validation
✓ Comprehensive testing

This implementation provides a complete, production-ready system for managing patient queues in the doctor appointment system with support for both scheduled appointments and walk-in patients.