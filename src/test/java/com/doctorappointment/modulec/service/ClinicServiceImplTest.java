package com.doctorappointment.modulec.service;

import com.doctorappointment.modulec.dto.ClinicDTO;
import com.doctorappointment.modulec.entity.Clinic;
import com.doctorappointment.modulec.repository.ClinicRepository;
import com.doctorappointment.modulec.service.impl.ClinicServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClinicServiceImplTest {

    @Mock
    private ClinicRepository clinicRepository;

    @InjectMocks
    private ClinicServiceImpl clinicService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllClinics_ShouldReturnListOfClinics() {
        // Given
        ArrayList<Clinic> clinics = new ArrayList<>();
        clinics.add(new Clinic("Test Clinic", "123 Test St", "123-456-7890", "test@test.com"));
        when(clinicRepository.findAll()).thenReturn(clinics);

        // When
        var result = clinicService.getAllClinics();

        // Then
        assertEquals(1, result.size());
        verify(clinicRepository, times(1)).findAll();
    }

    @Test
    void getClinicById_WithValidId_ShouldReturnClinic() {
        // Given
        Long id = 1L;
        Clinic clinic = new Clinic("Test Clinic", "123 Test St", "123-456-7890", "test@test.com");
        when(clinicRepository.findById(id)).thenReturn(Optional.of(clinic));

        // When
        var result = clinicService.getClinicById(id);

        // Then
        assertTrue(result.isPresent());
        assertEquals("Test Clinic", result.get().getName());
        verify(clinicRepository, times(1)).findById(id);
    }

    @Test
    void getClinicById_WithInvalidId_ShouldReturnEmpty() {
        // Given
        Long id = 999L;
        when(clinicRepository.findById(id)).thenReturn(Optional.empty());

        // When
        var result = clinicService.getClinicById(id);

        // Then
        assertFalse(result.isPresent());
        verify(clinicRepository, times(1)).findById(id);
    }

    @Test
    void createClinic_ShouldSaveAndReturnClinic() {
        // Given
        ClinicDTO clinicDTO = new ClinicDTO(null, "New Clinic", "456 New St", "456-789-0123", "new@test.com", null, null);
        Clinic clinic = new Clinic("New Clinic", "456 New St", "456-789-0123", "new@test.com");
        when(clinicRepository.save(any(Clinic.class))).thenReturn(clinic);

        // When
        var result = clinicService.createClinic(clinicDTO);

        // Then
        assertNotNull(result);
        assertEquals("New Clinic", result.getName());
        verify(clinicRepository, times(1)).save(any(Clinic.class));
    }

    @Test
    void updateClinic_WithValidId_ShouldUpdateAndReturnClinic() {
        // Given
        Long id = 1L;
        Clinic existingClinic = new Clinic("Old Clinic", "123 Old St", "123-456-7890", "old@test.com");
        ClinicDTO clinicDTO = new ClinicDTO(null, "Updated Clinic", "456 Updated St", "456-789-0123", "updated@test.com", null, null);
        when(clinicRepository.findById(id)).thenReturn(Optional.of(existingClinic));
        when(clinicRepository.save(any(Clinic.class))).thenReturn(existingClinic);

        // When
        var result = clinicService.updateClinic(id, clinicDTO);

        // Then
        assertNotNull(result);
        assertEquals("Updated Clinic", result.getName());
        verify(clinicRepository, times(1)).findById(id);
        verify(clinicRepository, times(1)).save(any(Clinic.class));
    }

    @Test
    void deleteClinic_WithValidId_ShouldDeleteClinic() {
        // Given
        Long id = 1L;

        // When
        clinicService.deleteClinic(id);

        // Then
        verify(clinicRepository, times(1)).deleteById(id);
    }
}