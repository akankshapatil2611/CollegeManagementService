package com.college.CollegeManagementSystem.service;

import com.college.CollegeManagementSystem.Repository.StudentRepository;
import com.college.CollegeManagementSystem.Repository.SubjectRepository;
import com.college.CollegeManagementSystem.dto.StudentDto;
import com.college.CollegeManagementSystem.entity.Student;
import com.college.CollegeManagementSystem.entity.Subject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    @Transactional
    public Student enrollStudentwith2Subjects(List<Long> subject_id, String name){

        List<Subject> subjects = subjectRepository.findAllById(subject_id);

        Student stud = Student.builder()
                .name(name)
                .subjects(subjects)
                .build();
        studentRepository.save(stud);

        return stud;
    }


    @Transactional
    public StudentDto getStudentById(Long id)
    {
        Student stud = studentRepository.findById(id).orElseThrow();

        List<String> subjects = stud.getSubjects()
                .stream()
                .map(Subject :: getTitle)
                .collect(Collectors.toList());

        return new StudentDto(stud.getName(), subjects);
    }


}
