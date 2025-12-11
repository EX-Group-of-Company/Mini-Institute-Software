package com.magneq_soft.controller;



import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.magneq_soft.model.FrasherForm;
import com.magneq_soft.services.FrasherFormRequest;
import com.magneq_soft.services.FrasherFormService;

@RestController
@RequestMapping("/api/frasher_form")
@CrossOrigin
public class FrasherFormController {

    private final FrasherFormService service;

    public FrasherFormController(FrasherFormService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> saveForm(@ModelAttribute FrasherFormRequest request) {

        FrasherForm saved = service.saveForm(request);

        JSONObject res = new JSONObject();
        res.put("status", "success");
        res.put("message", "Form submitted successfully");
        res.put("id", saved.getId());

        return ResponseEntity.ok(res.toString());
    }
}

