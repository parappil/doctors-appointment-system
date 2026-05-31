package com.doctorappointment.admin.repository;

import com.doctorappointment.admin.model.AIInsight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AIInsightRepository extends JpaRepository<AIInsight, Long> {
}