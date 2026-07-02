package com.college.CollegeManagementSystem.service;

import com.college.CollegeManagementSystem.Repository.ProfessorRepository;
import com.college.CollegeManagementSystem.Repository.SubjectRepository;
import com.college.CollegeManagementSystem.entity.Professor;
import com.college.CollegeManagementSystem.entity.Student;
import com.college.CollegeManagementSystem.entity.Subject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    private final SubjectRepository subjectRepository;

    @Transactional
    public Professor createProfessor(Professor professor)
    {
        Professor professor1 = Professor.builder()
                .name(professor.getName())
                .build();

        professorRepository.save(professor1);

        // create subject
        Subject c = Subject.builder().title("C++").professor(professor1).build();
        Subject java = Subject.builder().title("Java").professor(professor1).build();
        Subject python = Subject.builder().title("python").professor(professor1).build();

        subjectRepository.saveAll(Arrays.asList(c, java, python));

        professor1.setSubjectList(Arrays.asList(c, java, python));

        return professor1;
    }

    @Transactional
    public List<Subject> fetchAllSubjectTaughtbyProfessor(Long id){

        Professor p1 = professorRepository.findById(id).orElseThrow();
        List<Subject> subjects = p1.getSubjectList();
        for(Subject s : subjects){
            System.out.println(s.getTitle() + " " + s.getProfessor().getName());
        }
        return subjects;
    }
}
