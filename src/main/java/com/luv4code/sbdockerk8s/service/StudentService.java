package com.luv4code.sbdockerk8s.service;

import com.luv4code.sbdockerk8s.entity.Student;
import com.luv4code.sbdockerk8s.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository repository;

    public Student createStudent(Student student){
        return repository.save(student);
    }

    public List<Student> getAllStudents(){
        return repository.findAll();
    }
}
