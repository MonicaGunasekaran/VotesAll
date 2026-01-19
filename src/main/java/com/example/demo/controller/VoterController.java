package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Voter;
import com.example.demo.service.VoterService;

@RestController
@RequestMapping("/voters")
public class VoterController {
	@Autowired
    private  VoterService voterService;
    @GetMapping("/{voterId}")
    public Voter getVoter(@PathVariable String voterId) {
        return voterService.getVoter(voterId);
    }
    @PutMapping("/{epic}/age")
    public Voter setVoter(@PathVariable String epic, @RequestParam Integer age) {
    	return voterService.updateVoterAge(epic, age);
    }
    @DeleteMapping("/{epic}")
    public String deleteVoter(@PathVariable String epic) {
        voterService.deleteVoter(epic);
        return "Voter deleted and cache evicted";
    }

}
