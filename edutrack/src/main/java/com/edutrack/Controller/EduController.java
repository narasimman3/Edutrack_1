package com.edutrack.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import com.edutrack.Model.Students;
import com.edutrack.Repository.Edurepository;


@Controller
public class EduController {

    @Autowired
    Edurepository repo;
    
    // Empty index from the main mapping
    @GetMapping("/main")
    public String registerpage( Model model){
        model.addAttribute("students",new Students() );
        return"register";
    }
    // from index page to post the value into main mapping
    @PostMapping ("/main")
    public String registered(@ModelAttribute Students std,Model model){
        Optional<Students> rollnum=repo.findByRollnumber(std.getRollnumber());

    // If Already RollNumber is Exists
        if (rollnum.isPresent()) {
            model.addAttribute("message1", "Already Registered this RollNumber..!");
            return "register";
            
        }
        // save the data into the Database
        repo.save(std);
        model.addAttribute("message2", "Registration Succesfull...!");
        
        return"register";
    }


}