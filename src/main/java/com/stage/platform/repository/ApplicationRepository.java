package com.stage.platform.repository;

import com.stage.platform.entity.Application;
import com.stage.platform.entity.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStudentId(Long studentId);
    List<Application> findByOfferId(Long offerId);
    List<Application> findByStatus(ApplicationStatus status);
    long countByStatus(ApplicationStatus status);