package com.abhinay.bugtracker.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CreateBugController {

    @PostMapping("/projects")
    public String createBug() {
        return "201";
    }
}
