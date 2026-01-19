package com.example.demo.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.demo.model.Voter;
import com.example.demo.projection.VoterView;
import com.example.demo.repository.VoterRepository;
@Service
public class VoterService {

    private final VoterRepository voterRepository;

    public VoterService(VoterRepository voterRepository) {
        this.voterRepository = voterRepository;
    }

    @Cacheable(value = "voter", key = "#epic")
    public Voter getVoter(String epic) {
        return voterRepository.findByEpicNumber(epic);
    }
    @CachePut(value="voter",key="#epic")
    public Voter updateVoterAge(String epic, Integer newAge) {
    	Voter voter=voterRepository.findByEpicNumber(epic);
    	voter.setAge(newAge);
    	return voterRepository.save(voter);
    }
    @CacheEvict(value = "voter", key = "#epic")
    public void deleteVoter(String epic) {
        voterRepository.deleteByEpicNumber(epic);
    }
}
