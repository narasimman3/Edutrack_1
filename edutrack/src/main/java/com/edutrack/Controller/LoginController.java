package com.edutrack.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.edutrack.Model.Students;
import com.edutrack.Repository.Edurepository;

@Controller
public class LoginController {
    @Autowired
    Edurepository repository;

    @GetMapping("/login")
    public String loginpage(){
        return "login";
    }


    @PostMapping("/login")
    public String loginpost(@RequestParam String name,@RequestParam String rollnumber, Model model){
        
        Optional<Students> roll=repository.findByRollnumber(rollnumber);
        if (roll.isPresent()) {

            model.addAttribute("loginmessage1", "Login Successfull");
            return "login";
        }
        model.addAttribute("loginmessage2", "login failed");
        return "login";
    }
}
