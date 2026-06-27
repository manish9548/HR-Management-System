package com.hr.HR_management_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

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
    public String dashBoard(@RequestParam("username") String username, @RequestParam("password") String password, Model model) {
        System.out.println("User name and password :" + username + " -" + password);

        if (username.equals("123456") && password.equals("abcd")) {
            model.addAttribute("error", false);

            // Pure fragment ka standard path string pass kar rahe hain
            model.addAttribute("view", "dashboard :: content");
            return "base";
        } else {
            model.addAttribute("error", true);
            return "login";
        }
    }

    }

