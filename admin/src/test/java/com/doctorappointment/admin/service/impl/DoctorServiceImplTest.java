package com.doctorappointment.admin.service.impl;

import com.doctorappointment.admin.dto.DoctorDTO;
import com.doctorappointment.admin.model.Doctor;
import com.doctorappointment.admin.repository.DoctorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorServiceImplTest {

    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private DoctorServiceImpl doctorService;

    private Doctor doctor;
    private DoctorDTO doctorDTO;

    @BeforeEach
    void setUp() {
        doctor = new Doctor("John", "Doe", "john.doe@example.com", "Cardiology", "MD12345", "555-1234");
        doctor.setId(1L);

        doctorDTO = new DoctorDTO();
        doctorDTO.setFirstName("John");
        doctorDTO.setLastName("Doe");
        doctorDTO.setEmail("john.doe@example.com");
        doctorDTO.setSpecialization("Cardiology");
        doctorDTO.setLicenseNumber("MD12345");
        doctorDTO.setPhone("555-1234");
    }

    @Test
    void getAllDoctors_ReturnsAllDoctors() {
        // Given
        when(doctorRepository.findAll()).thenReturn(Arrays.asList(doctor));

        // When
        List<DoctorDTO> doctors = doctorService.getAllDoctors();

        // Then
        assertEquals(1, doctors.size());
        assertEquals("John", doctors.get(0).getFirstName());
        assertEquals("Doe", doctors.get(0).getLastName());
        verify(doctorRepository, times(1)).findAll();
    }

    @Test
    void getDoctorById_ExistingId_ReturnsDoctor() {
        // Given
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));

        // When
        Optional<DoctorDTO> result = doctorService.getDoctorById(1L);

        // Then
        assertTrue(result.isPresent());
        assertEquals("John", result.get().getFirstName());
        assertEquals("Doe", result.get().getLastName());
        verify(doctorRepository, times(1)).findById(1L);
    }

    @Test
    void getDoctorById_NonExistingId_ReturnsEmpty() {
        // Given
        when(doctorRepository.findById(1L)).thenReturn(Optional.empty());

        // When
        Optional<DoctorDTO> result = doctorService.getDoctorById(1L);

        // Then
        assertFalse(result.isPresent());
        verify(doctorRepository, times(1)).findById(1L);
    }

    @Test
    void createDoctor_ReturnsCreatedDoctor() {
        // Given
        when(doctorRepository.save(any(Doctor.class))).thenReturn(doctor);

        // When
        DoctorDTO createdDoctor = doctorService.createDoctor(doctorDTO);

        // Then
        assertNotNull(createdDoctor);
        assertEquals("John", createdDoctor.getFirstName());
        assertEquals("Doe", createdDoctor.getLastName());
        verify(doctorRepository, times(1)).save(any(Doctor.class));
    }
}