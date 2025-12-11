package com.magneq_soft.services;


import org.springframework.stereotype.Service;

import com.magneq_soft.model.FrasherForm;
import com.magneq_soft.repository.FrasherFormRepository;

@Service
public class FrasherFormService {

    private final FrasherFormRepository repo;

    public FrasherFormService(FrasherFormRepository repo) {
        this.repo = repo;
    }

    public FrasherForm saveForm(FrasherFormRequest req) {

        FrasherForm form = new FrasherForm();

        form.setUserId(req.getUser_id());
        form.setSlipNo(req.getSlip_no());
        form.setFullName(req.getFull_name());
        form.setFatherName(req.getFather_name());
        form.setAge(req.getAge());
        form.setPhoneNo(req.getPhone_no());
        form.setEmail(req.getEmail());
        form.setQualification(req.getQualification());
        form.setPgYop(req.getPg_yop());
        form.setPgPercent(req.getPg_percent());
        form.setDegreeYop(req.getDegree_yop());
        form.setDegreePercent(req.getDegree_percent());
        form.setInterYop(req.getInter_yop());
        form.setInterPercent(req.getInter_percent());
        form.setSscYop(req.getSsc_yop());
        form.setSscPercent(req.getSsc_percent());
        form.setCollegeName(req.getCollege_name());
        form.setReferredBy(req.getReferred_by());
        
        System.out.println(form);
        return repo.save(form);
    }
}

