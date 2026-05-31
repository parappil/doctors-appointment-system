package com.doctorappointment.modulec.service;

import com.doctorappointment.modulec.dto.DoctorProfileDTO;
import java.util.List;
import java.util.Optional;

public interface DoctorProfileService {
    List<DoctorProfileDTO> getAllDoctors();
    Optional<DoctorProfileDTO> getDoctorById(Long id);
    DoctorProfileDTO createDoctor(DoctorProfileDTO doctorDTO);
    DoctorProfileDTO updateDoctor(Long id, DoctorProfileDTO doctorDTO);
    void deleteDoctor(Long id);
    boolean existsByEmail(String email);
}