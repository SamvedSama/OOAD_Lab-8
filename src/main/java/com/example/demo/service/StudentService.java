package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public boolean saveStudent(Student student) {
        // Check if email already exists
        List<Student> all = repository.findAll();
        for (Student s : all) {
            if (s.getEmail().equalsIgnoreCase(student.getEmail())) {
                return false; // duplicate found
            }
        }
        repository.save(student);
        return true; // saved successfully
    }
}