package com.ritwika.mcqplatform.model;


import jakarta.persistence.*;


@Entity
@Table(name="subjects")
public class Subject {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="subject_id")
    private Integer subjectId;



    @Column(name="subject_name")
    private String subjectName;



    public Integer getSubjectId(){

        return subjectId;

    }



    public void setSubjectId(Integer subjectId){

        this.subjectId = subjectId;

    }



    public String getSubjectName(){

        return subjectName;

    }



    public void setSubjectName(String subjectName){

        this.subjectName = subjectName;

    }

}