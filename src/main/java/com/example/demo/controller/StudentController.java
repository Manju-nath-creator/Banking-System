package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.student;
import com.example.demo.service.studentService;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private studentService service;

    @PostMapping("/add")
    public student addStudent(@RequestBody student s) {
        return service.saveStudent(s);
    }

    @GetMapping("/all")
    public List<student> getStudents() {
        return service.getAllStudents();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.deleteStudent(id);
        return "Deleted!";
    }
}
