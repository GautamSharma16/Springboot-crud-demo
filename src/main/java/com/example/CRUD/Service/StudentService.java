package com.example.CRUD.Service;

import com.example.CRUD.Model.Student;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {
    private Map<Integer, Student> students= new HashMap<>();

    public Student addStudent(Student student){
        students.put(student.getId(), student);
        return student;
    }

    public Student getStudent(int id){
        return students.get(id);
    }

    public Collection<Student> getAllStudent(){
        return students.values();
    }

    public Student updateStudent(int id, Student student){
        students.put(id, student);
        return student;
    }

    public void deleteStudent(int id){
        students.remove(id);
    }
}

