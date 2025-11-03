package com.studentmanagement.service;

import java.util.List;
import com.studentmanagement.entity.Student;

public interface StudentService {
    void addStudent(Student student);
    void updateStudent(Student student);
    void removeStudent(int id);
    Student findStudentById(int id);
    List<Student> listStudents();
}
