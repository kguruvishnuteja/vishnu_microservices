package com.example.student.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.student.model.Student;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> list = new ArrayList<>();

    @GetMapping
    public List<Student> getAll() {
        return list;
    }

    @PostMapping
    public Student add(@RequestBody Student s) {
        list.add(s);
        return s;
    }
}