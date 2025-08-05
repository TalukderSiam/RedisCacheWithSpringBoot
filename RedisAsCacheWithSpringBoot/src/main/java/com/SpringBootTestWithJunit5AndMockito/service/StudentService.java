package com.SpringBootTestWithJunit5AndMockito.service;



import java.util.List;

import com.SpringBootTestWithJunit5AndMockito.entity.Student;

public interface StudentService {
    Student saveStudent(Student student);
    Student getStudentById(Long id);
    List<Student> getAllStudents();
    Student updateStudent(Long id, Student student);
    void deleteStudent(Long id);
}
