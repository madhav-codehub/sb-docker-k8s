package com.luv4code.sbdockerk8s.repository;

import com.luv4code.sbdockerk8s.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
