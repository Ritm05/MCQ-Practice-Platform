package com.ritwika.mcqplatform.model;

import jakarta.persistence.*;


@Entity
@Table(name = "questions")
public class Question {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "question_id")
    private Integer questionId;



    @Column(name = "subject_id")
    private Integer subjectId;



    @Column(name = "question_text")
    private String questionText;



    @Column(name = "option_a")
    private String optionA;



    @Column(name = "option_b")
    private String optionB;



    @Column(name = "option_c")
    private String optionC;



    @Column(name = "option_d")
    private String optionD;



    @Column(name = "correct_option")
    private String correctOption;



    private String difficulty;



    public Integer getQuestionId(){

        return questionId;

    }



    public void setQuestionId(Integer questionId){

        this.questionId = questionId;

    }



    public Integer getSubjectId(){

        return subjectId;

    }



    public void setSubjectId(Integer subjectId){

        this.subjectId = subjectId;

    }



    public String getQuestionText(){

        return questionText;

    }



    public void setQuestionText(String questionText){

        this.questionText = questionText;

    }



    public String getOptionA(){

        return optionA;

    }



    public void setOptionA(String optionA){

        this.optionA = optionA;

    }



    public String getOptionB(){

        return optionB;

    }



    public void setOptionB(String optionB){

        this.optionB = optionB;

    }



    public String getOptionC(){

        return optionC;

    }



    public void setOptionC(String optionC){

        this.optionC = optionC;

    }



    public String getOptionD(){

        return optionD;

    }



    public void setOptionD(String optionD){

        this.optionD = optionD;

    }



    public String getCorrectOption(){

        return correctOption;

    }



    public void setCorrectOption(String correctOption){

        this.correctOption = correctOption;

    }



    public String getDifficulty(){

        return difficulty;

    }



    public void setDifficulty(String difficulty){

        this.difficulty = difficulty;

    }

}