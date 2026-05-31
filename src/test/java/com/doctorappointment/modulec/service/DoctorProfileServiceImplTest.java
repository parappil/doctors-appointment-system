package com.doctorappointment.modulec.service;

import com.doctorappointment.modulec.dto.DoctorProfileDTO;
import com.doctorappointment.modulec.entity.DoctorProfile;
import com.doctorappointment.modulec.repository.DoctorProfileRepository;
import com.doctorappointment.modulec.service.impl.DoctorProfileServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DoctorProfileServiceImplTest {

    @Mock
    private DoctorProfileRepository doctorProfileRepository;

    @InjectMocks
    private DoctorProfileServiceImpl doctorProfileService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllDoctors_ShouldReturnListOfDoctors() {
        // Given
        ArrayList<DoctorProfile> doctors = new ArrayList<>();
        doctors.add(new DoctorProfile("John", "Doe", "john.doe@test.com", "123-456-7890", 
                "Cardiology", "LIC123", 10, "Experienced cardiologist"));
        when(doctorProfileRepository.findAll()).thenReturn(doctors);

        // When
        var result = doctorProfileService.getAllDoctors();

        // Then
        assertEquals(1, result.size());
        verify(doctorProfileRepository, times(1)).findAll();
    }

    @Test
    void getDoctorById_WithValidId_ShouldReturnDoctor() {
        // Given
        Long id = 1L;
        DoctorProfile doctor = new DoctorProfile("John", "Doe", "john.doe@test.com", "123-456-7890", 
                "Cardiology", "LIC123", 10, "Experienced cardiologist");
        when(doctorProfileRepository.findById(id)).thenReturn(Optional.of(doctor));

        // When
        var result = doctorProfileService.getDoctorById(id);

        // Then
        assertTrue(result.isPresent());
        assertEquals("John", result.get().getFirstName());
        verify(doctorProfileRepository, times(1)).findById(id);
    }

    @Test
    void getDoctorById_WithInvalidId_ShouldReturnEmpty() {
        // Given
        Long id = 999L;
        when(doctorProfileRepository.findById(id)).thenReturn(Optional.empty());

        // When
        var result = doctorProfileService.getDoctorById(id);

        // Then
        assertFalse(result.isPresent());
        verify(doctorProfileRepository, times(1)).findById(id);
    }

    @Test
    void createDoctor_WithUniqueEmail_ShouldSaveAndReturnDoctor() {
        // Given
        DoctorProfileDTO doctorDTO = new DoctorProfileDTO(null, "Jane", "Smith", "jane.smith@test.com", "456-789-0123", 
                "Neurology", "LIC456", 8, "Neurologist");
        DoctorProfile doctor = new DoctorProfile("Jane", "Smith", "jane.smith@test.com", "456-789-0123", 
                "Neurology", "LIC456", 8, "Neurologist");
        when(doctorProfileRepository.existsByEmail("jane.smith@test.com")).thenReturn(false);
        when(doctorProfileRepository.save(any(DoctorProfile.class))).thenReturn(doctor);

        // When
        var result = doctorProfileService.createDoctor(doctorDTO);

        // Then
        assertNotNull(result);
        assertEquals("Jane", result.getFirstName());
        verify(doctorProfileRepository, times(1)).existsByEmail("jane.smith@test.com");
        verify(doctorProfileRepository, times(1)).save(any(DoctorProfile.class));
    }

    @Test
    void createDoctor_WithExistingEmail_ShouldThrowException() {
        // Given
        DoctorProfileDTO doctorDTO = new DoctorProfileDTO(null, "Jane", "Smith", "jane.smith@test.com", "456-789-0123", 
                "Neurology", "LIC456", 8, "Neurologist");
        when(doctorProfileRepository.existsByEmail("jane.smith@test.com")).thenReturn(true);

        // When & Then
        assertThrows(RuntimeException.class, () -> doctorProfileService.createDoctor(doctorDTO));
        verify(doctorProfileRepository, times(1)).existsByEmail("jane.smith@test.com");
    }

    @Test
    void updateDoctor_WithValidId_ShouldUpdateAndReturnDoctor() {
        // Given
        Long id = 1L;
        DoctorProfile existingDoctor = new DoctorProfile("John", "Doe", "john.doe@test.com", "123-456-7890", 
                "Cardiology", "LIC123", 10, "Experienced cardiologist");
        DoctorProfileDTO doctorDTO = new DoctorProfileDTO(null, "Updated", "Doctor", "updated@test.com", "456-789-0123", 
                "Neurology", "LIC456", 8, "Updated neurologist");
        when(doctorProfileRepository.findById(id)).thenReturn(Optional.of(existingDoctor));
        when(doctorProfileRepository.save(any(DoctorProfile.class))).thenReturn(existingDoctor);

        // When
        var result = doctorProfileService.updateDoctor(id, doctorDTO);

        // Then
        assertNotNull(result);
        assertEquals("Updated", result.getFirstName());
        verify(doctorProfileRepository, times(1)).findById(id);
        verify(doctorProfileRepository, times(1)).save(any(DoctorProfile.class));
    }

    @Test
    void deleteDoctor_WithValidId_ShouldDeleteDoctor() {
        // Given
        Long id = 1L;

        // When
        doctorProfileService.deleteDoctor(id);

        // Then
        verify(doctorProfileRepository, times(1)).deleteById(id);
    }

    @Test
    void existsByEmail_WithExistingEmail_ShouldReturnTrue() {
        // Given
        String email = "existing@test.com";
        when(doctorProfileRepository.existsByEmail(email)).thenReturn(true);

        // When
        var result = doctorProfileService.existsByEmail(email);

        // Then
        assertTrue(result);
        verify(doctorProfileRepository, times(1)).existsByEmail(email);
    }

    @Test
    void existsByEmail_WithNonExistingEmail_ShouldReturnFalse() {
        // Given
        String email = "nonexisting@test.com";
        when(doctorProfileRepository.existsByEmail(email)).thenReturn(false);

        // When
        var result = doctorProfileService.existsByEmail(email);

        // Then
        assertFalse(result);
        verify(doctorProfileRepository, times(1)).existsByEmail(email);
    }
}