package com.magneq_soft.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.magneq_soft.model.Skills;
import com.magneq_soft.services.SkillService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SkillsController {

    @Autowired
    private SkillService skillServices;  // ✅ correct injection

    @GetMapping("/skills")
    public List<Skills> getSkills() {
        return skillServices.getAllSkills(); // ✅ no more null
    }
}
