package com.doctorappointment.modulec.repository;

import com.doctorappointment.modulec.entity.DoctorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorProfileRepository extends JpaRepository<DoctorProfile, Long> {
    boolean existsByEmail(String email);
}