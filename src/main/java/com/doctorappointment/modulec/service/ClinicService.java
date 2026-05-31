package com.doctorappointment.modulec.service;

import com.doctorappointment.modulec.dto.ClinicDTO;
import java.util.List;
import java.util.Optional;

public interface ClinicService {
    List<ClinicDTO> getAllClinics();
    Optional<ClinicDTO> getClinicById(Long id);
    ClinicDTO createClinic(ClinicDTO clinicDTO);
    ClinicDTO updateClinic(Long id, ClinicDTO clinicDTO);
    void deleteClinic(Long id);
}