package com.example.it211_session06_miniproject.repository;

import com.example.it211_session06_miniproject.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
