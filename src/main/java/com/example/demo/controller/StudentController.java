package com.example.demo.controller;

import com.example.demo.model.Course;
import com.example.demo.model.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final CourseRepository courseRepository;


    @GetMapping("/search")
    public List<Student> findByName(@RequestParam String name) {
        return studentService.findByName(name);
    }

    @GetMapping("/older-than-20")
    public List<Student> findOlderThan20() {
        return studentService.findOlderThan20();
    }

    @GetMapping("/with-courses")
    public List<Student> getAllWithCourses() {
        return studentService.getAllWithCourses();
    }
    @PostMapping
    public void createStudent(@RequestBody Student student) {
        studentService.createStudent(student);
    }
    @PostMapping("/courses")
    public void createCourse(@RequestBody Course course) {
        courseRepository.save(course);
    }

}
