package com.ritwika.mcqplatform.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name="attempts")
public class Attempt {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name="user_id")
    private Integer userId;


    @Column(name="subject_id")
    private Integer subjectId;


    @Column(name="total_questions")
    private Integer totalQuestions;


    @Column(name="correct_answers")
    private Integer correctAnswers;


    private Double percentage;


    private Integer score;


    @Column(name="attempted_at")
    private LocalDateTime attemptedAt;



    public Long getId(){
        return id;
    }



    public Integer getUserId(){
        return userId;
    }


    public void setUserId(Integer userId){
        this.userId=userId;
    }



    public Integer getSubjectId(){
        return subjectId;
    }


    public void setSubjectId(Integer subjectId){
        this.subjectId=subjectId;
    }



    public Integer getTotalQuestions(){
        return totalQuestions;
    }


    public void setTotalQuestions(Integer totalQuestions){
        this.totalQuestions=totalQuestions;
    }



    public Integer getCorrectAnswers(){
        return correctAnswers;
    }


    public void setCorrectAnswers(Integer correctAnswers){
        this.correctAnswers=correctAnswers;
    }



    public Double getPercentage(){
        return percentage;
    }


    public void setPercentage(Double percentage){
        this.percentage=percentage;
    }



    public Integer getScore(){
        return score;
    }


    public void setScore(Integer score){
        this.score=score;
    }



    public LocalDateTime getAttemptedAt(){
        return attemptedAt;
    }


}