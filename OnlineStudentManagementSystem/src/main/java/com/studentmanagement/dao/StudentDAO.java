package com.studentmanagement.dao;

import java.util.List;
import com.studentmanagement.entity.Student;

public interface StudentDAO {
    void saveStudent(Student student);
    void updateStudent(Student student);
    void deleteStudent(int id);
    Student getStudentById(int id);
    List<Student> getAllStudents();
}
