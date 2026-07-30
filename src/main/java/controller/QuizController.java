package com.ritwika.mcqplatform.controller;


import com.ritwika.mcqplatform.model.Attempt;
import com.ritwika.mcqplatform.model.Question;
import com.ritwika.mcqplatform.model.User;

import com.ritwika.mcqplatform.repository.AttemptRepository;
import com.ritwika.mcqplatform.repository.QuestionRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



@Controller
public class QuizController {



    @Autowired
    private QuestionRepository questionRepository;



    @Autowired
    private AttemptRepository attemptRepository;





    // Start Quiz

    @GetMapping("/quiz/start")
    public String startQuiz(

            @RequestParam Integer subject,

            @RequestParam(defaultValue = "10") Integer count,

            Model model

    ) {



        List<Question> questions =
                questionRepository.findRandomQuestions(
                        subject,
                        count
                );



        model.addAttribute(
                "questions",
                questions
        );


        model.addAttribute(
                "subjectId",
                subject
        );


        return "quiz";

    }






    // Submit Quiz

    @PostMapping("/quiz/submit")
    public String submitQuiz(

            @RequestParam Map<String,String> answers,

            HttpSession session,

            Model model

    ) {



        int score = 0;

        int total = 0;


        Integer subjectId = null;



        List<Question> attemptedQuestions =
                new ArrayList<>();



        Map<Integer,String> selectedAnswers =
                new HashMap<>();






        for(Map.Entry<String,String> entry : answers.entrySet()) {



            String key = entry.getKey();



            // Hidden subject id
            if(key.equals("subjectId")) {



                subjectId =
                        Integer.parseInt(
                                entry.getValue()
                        );



                continue;

            }





            total++;




            Integer questionId =
                    Integer.parseInt(key);




            String selectedAnswer =
                    entry.getValue();





            Question question =
                    questionRepository
                            .findById(questionId)
                            .orElse(null);






            if(question != null) {



                attemptedQuestions.add(question);



                selectedAnswers.put(
                        questionId,
                        selectedAnswer
                );






                if(selectedAnswer.equalsIgnoreCase(
                        question.getCorrectOption()
                )) {


                    score++;


                }



            }



        }






        double percentage =

                total == 0 ?

                        0 :

                        (score * 100.0) / total;







        // Save Attempt

        Attempt attempt =
                new Attempt();



        attempt.setSubjectId(
                subjectId
        );



        attempt.setTotalQuestions(
                total
        );



        attempt.setCorrectAnswers(
                score
        );



        attempt.setPercentage(
                percentage
        );



        attempt.setScore(
                score
        );






        User user =
                (User)
                        session.getAttribute(
                                "loggedInUser"
                        );




        if(user != null) {


            attempt.setUserId(
                    user.getUserId()
            );


        }





        attemptRepository.save(
                attempt
        );








        // Send data to result page

        model.addAttribute(
                "score",
                score
        );



        model.addAttribute(
                "total",
                total
        );



        model.addAttribute(
                "percentage",
                percentage
        );



        model.addAttribute(
                "questions",
                attemptedQuestions
        );



        model.addAttribute(
                "selectedAnswers",
                selectedAnswers
        );





        return "result";


    }



}