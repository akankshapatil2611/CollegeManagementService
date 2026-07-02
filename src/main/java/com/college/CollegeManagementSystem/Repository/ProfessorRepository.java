package com.college.CollegeManagementSystem.Repository;

import com.college.CollegeManagementSystem.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}