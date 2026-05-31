package com.doctorappointment.admin.service;

import com.doctorappointment.admin.dto.DoctorDTO;
import com.doctorappointment.admin.model.Doctor;
import java.util.List;
import java.util.Optional;

public interface DoctorService {
    List<DoctorDTO> getAllDoctors();
    Optional<DoctorDTO> getDoctorById(Long id);
    DoctorDTO createDoctor(DoctorDTO doctorDTO);
    DoctorDTO updateDoctor(Long id, DoctorDTO doctorDTO);
    void deleteDoctor(Long id);
    List<DoctorDTO> getDoctorsBySpecialization(String specialization);
}