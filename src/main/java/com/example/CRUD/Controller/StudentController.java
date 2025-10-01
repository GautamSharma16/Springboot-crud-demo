package com.example.CRUD.Controller;

import com.example.CRUD.Model.Student;
import com.example.CRUD.Service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.text.CollationElementIterator;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return service.addStudent(student);
    }

    @GetMapping("/{id}")
    public Student read(@PathVariable int id) {
        return service.getStudent(id);
    }

    @GetMapping
    public Collection<Student> readAll() {
        return service.getAllStudent();
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable int id, @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String Delete(@PathVariable int id){
        service.deleteStudent(id);
        return "deleted student with ID:" + id;

        }



}