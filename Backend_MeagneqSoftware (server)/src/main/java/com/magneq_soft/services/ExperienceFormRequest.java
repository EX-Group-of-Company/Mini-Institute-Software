package com.magneq_soft.services;


import lombok.Data;

@Data
public class ExperienceFormRequest {

    private String user_id;
    private String slip_no;
    private String name;
    private String qualification;
    private String total_exp;
    private String relevant_exp;
    private String current_ctc;
    private String expected_ctc;
    private String phone_no;
    private String email;
    private String company_name;
    private String technology;
    private String notice_period;
}

