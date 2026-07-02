package com.college.CollegeManagementSystem.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfessorDto {

    private Long id;
    private String name;
    private List<SubjectDto> subjects;
}
