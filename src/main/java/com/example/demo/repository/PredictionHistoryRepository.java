package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.PredictionHistory;

@Repository
public interface PredictionHistoryRepository
        extends JpaRepository<PredictionHistory, Long> {

}