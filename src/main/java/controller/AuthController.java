package com.ritwika.mcqplatform.controller;


import com.ritwika.mcqplatform.model.User;
import com.ritwika.mcqplatform.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;



@Controller
public class AuthController {


    @Autowired
    private UserRepository userRepository;



    @GetMapping("/register")
    public String registerPage(){

        return "register";

    }




    @PostMapping("/register")
    public String register(User user){

        userRepository.save(user);

        return "redirect:/login";

    }





    @GetMapping("/login")
    public String loginPage(){

        return "login";

    }





    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session
    ){


        Optional<User> optionalUser =
                userRepository.findByEmail(email);



        if(optionalUser.isPresent()){


            User user = optionalUser.get();



            if(user.getPassword().equals(password)){


                session.setAttribute(
                        "loggedInUser",
                        user
                );


                return "redirect:/dashboard";

            }

        }



        return "redirect:/login?error=true";


    }





    @GetMapping("/logout")
    public String logout(HttpSession session){


        session.invalidate();


        return "redirect:/";

    }


}