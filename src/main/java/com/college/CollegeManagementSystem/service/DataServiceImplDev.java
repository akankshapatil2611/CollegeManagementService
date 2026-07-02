package com.college.CollegeManagementSystem.service;

import org.springframework.stereotype.Service;

@Service
public class DataServiceImplDev implements DataService{


    @Override
    public String getData() {
        return "Dev Data";
    }
}
