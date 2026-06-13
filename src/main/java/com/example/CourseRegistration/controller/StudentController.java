package com.example.CourseRegistration.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CourseRegistration.model.Student;
import com.example.CourseRegistration.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
@Validated
public class StudentController {
	@Autowired
	private StudentService service;
	
	@PostMapping
	public Student RegisterStudent(@Valid @RequestBody Student student) {
		return service.registerStudent(student);
	}
	
	@GetMapping
	public List<Student> getAllStudent(){
		return service.getAllStudents();
	}
	
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable int id) {
		return service.getStudentById(id);
	}

    // Delete Registration
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        return service.deleteStudent(id);
    }

}
