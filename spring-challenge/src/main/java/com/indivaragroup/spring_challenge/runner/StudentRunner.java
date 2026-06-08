package com.indivaragroup.spring_challenge.runner;

import com.indivaragroup.spring_challenge.service.StudentService;
import org.springframework.stereotype.Component;

@Component
public class StudentRunner {
    private final StudentService studentService;

    public StudentRunner(StudentService studentService) {
        this.studentService = studentService;
    }

    public void run() {
        studentService.addStudent("Budi", 1);
        studentService.addStudent("Andi", 2);
        studentService.addStudent("Siti", 3);

        studentService.getAllStudents().forEach(student ->
                System.out.println(student.getName() + ", ID: " + student.getId()));

        var studentById =  studentService.getStudentById(1);
        System.out.println(studentById.getName());

    }
}
