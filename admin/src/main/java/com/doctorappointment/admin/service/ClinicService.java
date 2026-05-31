package com.doctorappointment.admin.service;

import com.doctorappointment.admin.dto.ClinicDTO;
import com.doctorappointment.admin.model.Clinic;
import java.util.List;
import java.util.Optional;

public interface ClinicService {
    List<ClinicDTO> getAllClinics();
    Optional<ClinicDTO> getClinicById(Long id);
    ClinicDTO createClinic(ClinicDTO clinicDTO);
    ClinicDTO updateClinic(Long id, ClinicDTO clinicDTO);
    void deleteClinic(Long id);
}