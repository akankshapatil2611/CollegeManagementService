package com.college.CollegeManagementSystem.controller;

import com.college.CollegeManagementSystem.dto.CreateProfessorRequest;
import com.college.CollegeManagementSystem.dto.ProfessorDto;
import com.college.CollegeManagementSystem.dto.SubjectDto;
import com.college.CollegeManagementSystem.entity.Professor;
import com.college.CollegeManagementSystem.entity.Subject;
import com.college.CollegeManagementSystem.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/professors")
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorService professorService;

    @PostMapping
    public ResponseEntity<ProfessorDto> createProfessor(@RequestBody CreateProfessorRequest request) {
        Professor professor = Professor.builder()
                .name(request.getName())
                .build();

        Professor created = professorService.createProfessor(professor);
        return ResponseEntity.status(HttpStatus.CREATED).body(toProfessorDto(created));
    }

    @GetMapping("/{id}/subjects")
    public List<SubjectDto> getSubjectsTaughtByProfessor(@PathVariable Long id) {
        return professorService.fetchAllSubjectTaughtbyProfessor(id).stream()
                .map(this::toSubjectDto)
                .collect(Collectors.toList());
    }

    private ProfessorDto toProfessorDto(Professor professor) {
        List<SubjectDto> subjects = professor.getSubjectList().stream()
                .map(this::toSubjectDto)
                .collect(Collectors.toList());

        return ProfessorDto.builder()
                .id(professor.getId())
                .name(professor.getName())
                .subjects(subjects)
                .build();
    }

    private SubjectDto toSubjectDto(Subject subject) {
        return new SubjectDto(subject.getId(), subject.getTitle());
    }
}
