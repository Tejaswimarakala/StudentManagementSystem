package org.example.service.impl;

import org.example.entity.Student;
import org.example.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class studentInterface implements StudentService {

    @Override
    public Student createStudent(Student student) {
        studentList.add(student);
        return student;
    }

    @Override
    public List<Student> getallStudents() {
        return studentList;
    }

    @Override
    public Student getStudentById(Integer id) {
        return studentList.stream()
                .filter(s->s.getId().equals(id))
                .findFirst()
                .orElse(null);

    }


    @Override
    public Student updateStudent(Student student) {
        Student existing= getStudentById(student.getId());
        if(existing != null){
            studentList.remove(existing);
            studentList.add(student);
        }
        return student;
    }

    @Override
    public Student deleteStudent(Integer id) {
        Student existing = getStudentById(id);
        if (existing != null) {
            studentList.remove(existing);
        }
        return null;
    }

    public List<Student> studentList =new ArrayList<>();

    {
    studentList.add(Student.builder()
                    .id(1)
                    .name("Teju")
                    .branch("CSE")
                    .mail("teju@gmail.com")
            .build());
    studentList.add(Student.builder().id(2).name("Govind").branch("CSE").mail("govind@gmail.com")
            .build());
    }
}
