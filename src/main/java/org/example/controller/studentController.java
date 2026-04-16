package org.example.controller;


import org.example.entity.Student;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("student")
public class studentController {
    @Autowired
   private StudentService studentService;

    @PostMapping
    public Student creatStudent( @RequestBody Student student){
        return  studentService.createStudent(student);
    }

    @GetMapping
    public List<Student> getallStudents(){
        return studentService.getallStudents();
    }

    @GetMapping("/{id}")
    public Student getById( @PathVariable Integer id){
        return studentService.getStudentById(id);
    }

    @PutMapping
    public Student update( @RequestBody Student student){
        return  studentService.updateStudent(student);
    }

    @DeleteMapping("/{id}")
    public Student delete(@PathVariable Integer id){
        return studentService.deleteStudent(id);
    }
}
