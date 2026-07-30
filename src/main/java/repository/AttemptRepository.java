package com.ritwika.mcqplatform.repository;


import com.ritwika.mcqplatform.model.Attempt;

import org.springframework.data.jpa.repository.JpaRepository;



public interface AttemptRepository
        extends JpaRepository<Attempt, Long> {


}