package com.hr.HR_management_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class HrController {
    @GetMapping("/login")
    public String login(){

        return "login";
    }
    @GetMapping("/forgot-password")
    public String forgotPassword(){
        return "forgot-password";
    }
    @GetMapping("/dashboard")
    public String dashBoard(){
        return "dashboard";
    }

    }

