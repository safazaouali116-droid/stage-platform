package com.stage.platform.repository;

import com.stage.platform.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findBySpecialite(String specialite);
    List<Student> findByNiveauEtude(String niveau);
}