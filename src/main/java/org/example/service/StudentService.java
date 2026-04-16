package org.example.service;

import org.example.entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {
    Student createStudent(Student student);
    List<Student> getallStudents();
    Student getStudentById(Integer id);
    Student updateStudent(Student student);
    Student deleteStudent(Integer id);
}
