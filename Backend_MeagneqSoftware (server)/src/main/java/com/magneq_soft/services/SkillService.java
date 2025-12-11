package com.magneq_soft.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.magneq_soft.model.Skills;
import com.magneq_soft.repository.SkillRepository;

@Service
public class SkillService {

	
    @Autowired
    private SkillRepository skillRepository;

    public List<Skills> getAllSkills() {
        return skillRepository.findAll();
    }
}
