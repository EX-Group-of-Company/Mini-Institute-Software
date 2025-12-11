package com.magneq_soft.services;


import org.springframework.stereotype.Service;

import com.magneq_soft.model.ExperienceForm;
import com.magneq_soft.repository.ExperienceFormRepository;

@Service
public class ExperienceFormService {

    private final ExperienceFormRepository repo;

    public ExperienceFormService(ExperienceFormRepository repo) {
        this.repo = repo;
    }

    public ExperienceForm saveExperience(ExperienceFormRequest req) {

        ExperienceForm form = new ExperienceForm();

//        form.setUserId(req.getUser_id());
        form.setSlipNo(req.getSlip_no());
        form.setName(req.getName());
        form.setQualification(req.getQualification());
        form.setTotalExp(req.getTotal_exp());
        form.setRelevantExp(req.getRelevant_exp());
        form.setCurrentCtc(req.getCurrent_ctc());
        form.setExpectedCtc(req.getExpected_ctc());
        form.setPhoneNo(req.getPhone_no());
        form.setEmail(req.getEmail());
        form.setCompanyName(req.getCompany_name());
        form.setTechnology(req.getTechnology());
        form.setNoticePeriod(req.getNotice_period());

        return repo.save(form);
    }
}

