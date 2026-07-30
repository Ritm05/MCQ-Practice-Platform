package com.ritwika.mcqplatform.controller;


import com.ritwika.mcqplatform.model.Attempt;
import com.ritwika.mcqplatform.repository.AttemptRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.List;


@Controller
public class AttemptController {


    @Autowired
    private AttemptRepository attemptRepository;



    @GetMapping("/history")
    public String showHistory(Model model) {


        List<Attempt> attempts =
                attemptRepository.findAll();



        model.addAttribute(
                "attempts",
                attempts
        );


        return "history";

    }

}