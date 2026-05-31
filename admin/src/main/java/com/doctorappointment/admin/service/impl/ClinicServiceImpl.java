package com.doctorappointment.admin.service.impl;

import com.doctorappointment.admin.dto.ClinicDTO;
import com.doctorappointment.admin.model.Clinic;
import com.doctorappointment.admin.repository.ClinicRepository;
import com.doctorappointment.admin.service.ClinicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClinicServiceImpl implements ClinicService {
    
    @Autowired
    private ClinicRepository clinicRepository;
    
    @Override
    public List<ClinicDTO> getAllClinics() {
        return clinicRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<ClinicDTO> getClinicById(Long id) {
        return clinicRepository.findById(id).map(this::convertToDTO);
    }
    
    @Override
    public ClinicDTO createClinic(ClinicDTO clinicDTO) {
        Clinic clinic = convertToEntity(clinicDTO);
        Clinic savedClinic = clinicRepository.save(clinic);
        return convertToDTO(savedClinic);
    }
    
    @Override
    public ClinicDTO updateClinic(Long id, ClinicDTO clinicDTO) {
        Clinic existingClinic = clinicRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Clinic not found with id: " + id));
        
        existingClinic.setName(clinicDTO.getName());
        existingClinic.setAddress(clinicDTO.getAddress());
        existingClinic.setCity(clinicDTO.getCity());
        existingClinic.setState(clinicDTO.getState());
        existingClinic.setZipCode(clinicDTO.getZipCode());
        existingClinic.setPhone(clinicDTO.getPhone());
        existingClinic.setEmail(clinicDTO.getEmail());
        
        Clinic updatedClinic = clinicRepository.save(existingClinic);
        return convertToDTO(updatedClinic);
    }
    
    @Override
    public void deleteClinic(Long id) {
        clinicRepository.deleteById(id);
    }
    
    private ClinicDTO convertToDTO(Clinic clinic) {
        return new ClinicDTO(
                clinic.getId(),
                clinic.getName(),
                clinic.getAddress(),
                clinic.getCity(),
                clinic.getState(),
                clinic.getZipCode(),
                clinic.getPhone(),
                clinic.getEmail(),
                clinic.getCreatedAt(),
                clinic.getUpdatedAt()
        );
    }
    
    private Clinic convertToEntity(ClinicDTO clinicDTO) {
        Clinic clinic = new Clinic();
        clinic.setName(clinicDTO.getName());
        clinic.setAddress(clinicDTO.getAddress());
        clinic.setCity(clinicDTO.getCity());
        clinic.setState(clinicDTO.getState());
        clinic.setZipCode(clinicDTO.getZipCode());
        clinic.setPhone(clinicDTO.getPhone());
        clinic.setEmail(clinicDTO.getEmail());
        return clinic;
    }
}