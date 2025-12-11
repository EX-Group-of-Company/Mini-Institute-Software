package com.magneq_soft.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class ExperienceForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    private String userId;
    private String slipNo;
    private String name;
    private String qualification;
    private String totalExp;
    private String relevantExp;
    private String currentCtc;
    private String expectedCtc;
    private String phoneNo;
    private String email;
    private String companyName;
    private String technology;
    private String noticePeriod;
}

