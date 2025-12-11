package com.magneq_soft.services;


import lombok.Data;

@Data
public class FrasherFormRequest {

    private String user_id;
    private String slip_no;
    private String full_name;
    private String father_name;
    private String age;
    private String phone_no;
    private String email;
    private String qualification;
    private String pg_yop;
    private String pg_percent;
    private String degree_yop;
    private String degree_percent;
    private String inter_yop;
    private String inter_percent;
    private String ssc_yop;
    private String ssc_percent;
    private String college_name;
    private String referred_by;
}
