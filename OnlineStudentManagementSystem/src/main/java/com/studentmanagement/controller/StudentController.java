package com.studentmanagement.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import com.studentmanagement.entity.Student;
import com.studentmanagement.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    public void performDemo() {
        Student s1 = new Student("Raj Yadav", "Computer Science", 15000);
        studentService.addStudent(s1);

        List<Student> list = studentService.listStudents();
        System.out.println("All Students:");
        list.forEach(System.out::println);
    }
}
