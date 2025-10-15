package com.edutrack.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; //UI model
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.edutrack.Model.Students;
import com.edutrack.Repository.Edurepository;

@Controller
public class Cgpacontroller {


    @Autowired
    Edurepository repo;
    @GetMapping("/cgpa")
    public String cgpapage(){
        return "cgpa";
    }

    @PostMapping("/cgpa")

    public String cgpapost(@RequestParam("rollnumber") String rollnumber,@RequestParam("cgpa") double cgpa,Model model,Students std){
        Optional<Students> rollnum=repo.findByRollnumber(rollnumber);

        if (rollnum.isPresent()) {
            Students student =rollnum.get();
            student.setCgpa(cgpa);
            repo.save(student);
            model.addAttribute("name",student.getName());
            model.addAttribute("rollnumber",student.getRollnumber());
            model.addAttribute("department",student.getDepartment());
            model.addAttribute("dateofbirth",student.getDateofbirth());
            model.addAttribute("address",student.getAddress());
            model.addAttribute("cgpa",student.getCgpa());
            return"cgpa";
    }
       model.addAttribute("message", "Enter the correct RollNumber..!");
        return"cgpa";
    }

}
