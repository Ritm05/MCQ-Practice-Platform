package com.ritwika.mcqplatform.repository;


import com.ritwika.mcqplatform.model.Question;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;



public interface QuestionRepository extends JpaRepository<Question, Integer> {



    @Query(
            value = "SELECT * FROM questions " +
                    "WHERE subject_id = :subjectId " +
                    "ORDER BY RAND() " +
                    "LIMIT :count",
            nativeQuery = true
    )
    List<Question> findRandomQuestions(

            @Param("subjectId") Integer subjectId,

            @Param("count") Integer count

    );


}