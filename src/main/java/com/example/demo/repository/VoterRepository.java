package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Voter;
import com.example.demo.projection.VoterView;

import io.lettuce.core.dynamic.annotation.Param;

public interface VoterRepository extends JpaRepository<Voter, String> {

    Voter findByEpicNumber(String epicNumber);
    void deleteByEpicNumber(String epicNumber);
}
