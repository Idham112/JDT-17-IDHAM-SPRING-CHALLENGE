package com.indivaragroup.spring_challenge.service;

import com.indivaragroup.spring_challenge.model.Student;
import com.indivaragroup.spring_challenge.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void addStudent(String name, int id) {
        studentRepository.addStudent(new Student(name, id));
    }

    public List<Student> getAllStudents() {
        return studentRepository.getAllStudents();
    }

    public Student getStudentById(int id) {
        return studentRepository.getStudentById(id).orElse(null);
    }
}
