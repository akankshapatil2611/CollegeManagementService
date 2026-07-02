package com.college.CollegeManagementSystem.controller;

import com.college.CollegeManagementSystem.dto.EnrollStudentRequest;
import com.college.CollegeManagementSystem.dto.StudentDto;
import com.college.CollegeManagementSystem.entity.Student;
import com.college.CollegeManagementSystem.entity.Subject;
import com.college.CollegeManagementSystem.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentDto> enrollStudent(@RequestBody EnrollStudentRequest request) {
        Student student = studentService.enrollStudentwith2Subjects(
                request.getSubjectIds(),
                request.getName()
        );

        List<String> subjects = student.getSubjects().stream()
                .map(Subject::getTitle)
                .collect(Collectors.toList());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new StudentDto(student.getName(), subjects));
    }

    @GetMapping("/{id}")
    public StudentDto getStudent(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }
}
