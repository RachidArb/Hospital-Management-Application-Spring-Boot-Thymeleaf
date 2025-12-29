package com.example.hospital.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import com.example.hospital.entity.Patient;
import com.example.hospital.repository.PatientRepository;

@Controller
public class PatientController {
	@Autowired
	private PatientRepository patientrepository;

	@GetMapping("/index")
	public String index(Model model) {
		List<Patient> patients = patientrepository.findAll();
		model.addAttribute("patients", patients);
		return "patients";
	}

	@GetMapping("/deletemedecin")
	public String delete(@RequestParam(name = "id") Long id) {
		patientrepository.deleteById(id);
		return "redirect:/index";
	}

}
