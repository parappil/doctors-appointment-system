package com.doctorappointment.modulec.service.impl;

import com.doctorappointment.modulec.dto.DoctorProfileDTO;
import com.doctorappointment.modulec.entity.DoctorProfile;
import com.doctorappointment.modulec.repository.DoctorProfileRepository;
import com.doctorappointment.modulec.service.DoctorProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DoctorProfileServiceImpl implements DoctorProfileService {

    @Autowired
    private DoctorProfileRepository doctorProfileRepository;

    @Override
    public List<DoctorProfileDTO> getAllDoctors() {
        return doctorProfileRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<DoctorProfileDTO> getDoctorById(Long id) {
        return doctorProfileRepository.findById(id).map(this::convertToDTO);
    }

    @Override
    public DoctorProfileDTO createDoctor(DoctorProfileDTO doctorDTO) {
        if (doctorProfileRepository.existsByEmail(doctorDTO.getEmail())) {
            throw new RuntimeException("Doctor with email " + doctorDTO.getEmail() + " already exists");
        }
        
        DoctorProfile doctor = convertToEntity(doctorDTO);
        DoctorProfile savedDoctor = doctorProfileRepository.save(doctor);
        return convertToDTO(savedDoctor);
    }

    @Override
    public DoctorProfileDTO updateDoctor(Long id, DoctorProfileDTO doctorDTO) {
        DoctorProfile existingDoctor = doctorProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));

        existingDoctor.setFirstName(doctorDTO.getFirstName());
        existingDoctor.setLastName(doctorDTO.getLastName());
        existingDoctor.setEmail(doctorDTO.getEmail());
        existingDoctor.setPhone(doctorDTO.getPhone());
        existingDoctor.setSpecialty(doctorDTO.getSpecialty());
        existingDoctor.setLicenseNumber(doctorDTO.getLicenseNumber());
        existingDoctor.setExperienceYears(doctorDTO.getExperienceYears());
        existingDoctor.setBio(doctorDTO.getBio());

        DoctorProfile updatedDoctor = doctorProfileRepository.save(existingDoctor);
        return convertToDTO(updatedDoctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        doctorProfileRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return doctorProfileRepository.existsByEmail(email);
    }

    private DoctorProfileDTO convertToDTO(DoctorProfile doctor) {
        return new DoctorProfileDTO(
                doctor.getId(),
                doctor.getFirstName(),
                doctor.getLastName(),
                doctor.getEmail(),
                doctor.getPhone(),
                doctor.getSpecialty(),
                doctor.getLicenseNumber(),
                doctor.getExperienceYears(),
                doctor.getBio(),
                doctor.getCreatedAt(),
                doctor.getUpdatedAt()
        );
    }

    private DoctorProfile convertToEntity(DoctorProfileDTO doctorDTO) {
        return new DoctorProfile(
                doctorDTO.getFirstName(),
                doctorDTO.getLastName(),
                doctorDTO.getEmail(),
                doctorDTO.getPhone(),
                doctorDTO.getSpecialty(),
                doctorDTO.getLicenseNumber(),
                doctorDTO.getExperienceYears(),
                doctorDTO.getBio()
        );
    }
}