package com.studentmanagement.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.entity.Student;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentDAO studentDAO;

    @Override
    @Transactional
    public void addStudent(Student student) {
        studentDAO.saveStudent(student);
    }

    @Override
    @Transactional
    public void updateStudent(Student student) {
        studentDAO.updateStudent(student);
    }

    @Override
    @Transactional
    public void removeStudent(int id) {
        studentDAO.deleteStudent(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Student findStudentById(int id) {
        return studentDAO.getStudentById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> listStudents() {
        return studentDAO.getAllStudents();
    }
}
