package com.college.CollegeManagementSystem.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DataServiceImplProd implements DataService{


    @Override
    public String getData() {
        return "Prod Data";
    }
}
