package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.student;
import com.example.demo.repository.studentRepository;

import java.util.List;

@Service
public class studentService {

    @Autowired
    private studentRepository repo;

    public student saveStudent(student s) {
        return repo.save(s);
    }

    public List<student> getAllStudents() {
        return repo.findAll();
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }
}
