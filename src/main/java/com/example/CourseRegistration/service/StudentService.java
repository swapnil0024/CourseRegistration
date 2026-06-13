package com.example.CourseRegistration.service;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.CourseRegistration.Exception.StudentAlreadyExistsException;
import com.example.CourseRegistration.Exception.StudentNotFoundException;
import com.example.CourseRegistration.model.Student;


@Service
public class StudentService {

    private Map<Integer, Student> students = new HashMap<>();

    public Student registerStudent(Student student) {

        if (students.containsKey(student.getStudentId())) {
            throw new StudentAlreadyExistsException(
                    "Student with ID " + student.getStudentId() + " already exists");
        }

        students.put(student.getStudentId(), student);
        return student;
    }

    public List<Student> getAllStudents() {

        return new ArrayList<>(students.values());
    }

    public Student getStudentById(int id) {

        Student student = students.get(id);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student with ID " + id + " not found");
        }

        return student;
    }

    public String deleteStudent(int id) {

        Student student = students.remove(id);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student with ID " + id + " not found");
        }

        return "Registration Deleted";
    }
}