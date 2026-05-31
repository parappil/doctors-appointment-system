package com.doctorappointment.modulec.service.impl;

import com.doctorappointment.modulec.dto.ClinicDTO;
import com.doctorappointment.modulec.entity.Clinic;
import com.doctorappointment.modulec.repository.ClinicRepository;
import com.doctorappointment.modulec.service.ClinicService;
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
                clinic.getPhone(),
                clinic.getEmail(),
                clinic.getCreatedAt(),
                clinic.getUpdatedAt()
        );
    }

    private Clinic convertToEntity(ClinicDTO clinicDTO) {
        return new Clinic(
                clinicDTO.getName(),
                clinicDTO.getAddress(),
                clinicDTO.getPhone(),
                clinicDTO.getEmail()
        );
    }
}