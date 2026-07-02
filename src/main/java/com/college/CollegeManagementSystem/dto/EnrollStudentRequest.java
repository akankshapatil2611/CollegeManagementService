package com.college.CollegeManagementSystem.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollStudentRequest {

    private String name;
    private List<Long> subjectIds;
}
