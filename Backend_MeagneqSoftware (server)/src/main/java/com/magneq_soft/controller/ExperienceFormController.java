package com.magneq_soft.controller;

import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.magneq_soft.model.ExperienceForm;
import com.magneq_soft.services.ExperienceFormRequest;
import com.magneq_soft.services.ExperienceFormService;

@RestController
@RequestMapping("/api/experience_form")
@CrossOrigin
public class ExperienceFormController {

	private final ExperienceFormService service;

	public ExperienceFormController(ExperienceFormService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<String> handleExperienceForm(@ModelAttribute ExperienceFormRequest request) {
		ExperienceForm saved = service.saveExperience(request);
		JSONObject res = new JSONObject();
		res.put("status", "success");
		res.put("message", "Experience form submitted successfully");
		res.put("id", saved.getId());
		return ResponseEntity.ok(res.toString());
	}
}
