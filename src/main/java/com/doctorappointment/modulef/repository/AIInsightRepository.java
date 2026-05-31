package com.doctorappointment.modulef.repository;

import com.doctorappointment.modulef.entity.AIInsight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AIInsightRepository extends JpaRepository<AIInsight, Long> {
    List<AIInsight> findByConsultationId(Long consultationId);
}