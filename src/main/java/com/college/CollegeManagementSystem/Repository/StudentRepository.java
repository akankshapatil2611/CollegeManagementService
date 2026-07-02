package com.college.CollegeManagementSystem.Repository;

import com.college.CollegeManagementSystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}