package com.college.CollegeManagementSystem.Repository;

import com.college.CollegeManagementSystem.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

}