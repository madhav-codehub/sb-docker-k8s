package com.luv4code.sbdockerk8s.controller;

import com.luv4code.sbdockerk8s.entity.Student;
import com.luv4code.sbdockerk8s.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.createStudent(student));
    }


    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(service.getAllStudents());
    }
}
