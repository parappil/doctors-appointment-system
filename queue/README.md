# Queue & Token Management Module - Implementation Details

## Overview

This module implements queue management functionality for a doctor appointment system with AI report-insight capabilities. It handles:
1. Queue token entities with status tracking
2. Merging appointments with walk-ins
3. REST endpoints for staff interaction
4. Patient-facing queue views
5. Simple wait-time estimation algorithm

## Key Components

### 1. QueueToken Entity
- `QueueToken` JPA entity with fields for token tracking, patient info, appointment details, and status
- Status transitions: PENDING → ARRIVED → IN_CONSULT → COMPLETED or NO_SHOW
- Supports both booked appointments and walk-ins

### 2. Queue Management Algorithm
- Merges booked appointments and walk-ins for a specified doctor/clinic/date
- Sorts tokens chronologically (appointments first, then walk-ins)
- Maintains queue ordering based on appointment times

### 3. REST APIs

#### Staff Endpoints:
- `POST /api/queue/walk-ins` - Register new walk-in patients
- `PUT /api/queue/tokens/{tokenId}/status` - Update token status

#### Patient/Console Endpoints:
- `GET /api/queue/queue` - Get current queue snapshot for a doctor/clinic/day
- `GET /api/queue/queue/{clinicId}/{doctorId}/{date}` - Get scheduled queue for day

### 4. Wait-Time Estimation

The wait time calculation considers:
- Tokens that are already completed or no-show (0 wait time)
- Tokens currently in consultation or arrived (30 min wait time, assuming avg consultation)
- Pending tokens (0 wait time, as they haven't started yet)

### 5. Node BFF Integration

#### Clinic Console Integration:
```javascript
// Get current queue for a clinic and doctor
const queue = await fetch('/api/queue/queue?clinicId=1&doctorId=2&appointmentDate=2023-05-17T10:00:00')

// Update patient status (e.g., when patient arrives)
await fetch('/api/queue/tokens/123/status', {
  method: 'PUT',
  params: { status: 'ARRIVED' }
})
```

#### Patient App Integration:
```javascript
// Get queue position and estimated wait time
const queue = await fetch('/api/queue/queue?clinicId=1&doctorId=2&appointmentDate=2023-05-17T10:00:00')

// Show patient their token information
const patientToken = queue.find(token => token.patientId === patientId)
```

### 6. Data Model Relationships

```
Appointment (from appointment module) ↔ QueueToken (this module)
QueueToken ↔ Patient (from auth module)
QueueToken ↔ Doctor (from auth module)
QueueToken ↔ Clinic (from clinic module)
```

## Implementation Notes

1. Uses Spring Boot 3.x with Java 21
2. JPA entity framework for data persistence
3. Repository pattern for data access
4. Service layer encapsulates business logic
5. Clean separation of concerns between controller, service and repository

## Testing

Comprehensive tests cover:
- Token registration and retrieval
- Queue merging logic
- Status update handling
- Wait time calculation
- Edge cases and error conditions

This module provides a robust foundation for queue management and will integrate seamlessly with the Node.js BFF and other system components.