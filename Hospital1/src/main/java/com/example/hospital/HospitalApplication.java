package com.example.hospital;


import java.util.Date;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.hospital.entity.Patient;
import com.example.hospital.repository.PatientRepository;

@SpringBootApplication
public class HospitalApplication {
	public static void main(String[] args) {
		SpringApplication.run(HospitalApplication.class, args);
	}

	@Bean
	public CommandLineRunner start(PatientRepository patientRepository) {
		return args -> {
			Patient p1 = new Patient();
			p1.setNom("Doe");
			p1.setPrenom("John");
			p1.setScore(85);
			p1.setMalade(false);
			p1.setDateNaissance(new Date());
			Patient p2 = new Patient(null, "Smith", "Jane", new Date(), 1200, false, null);
			Patient p3 = Patient.builder().nom("Brown").prenom("Charlie").dateNaissance(new Date()).diagnosis("Cold")
					.score(70).malade(false).build();
			patientRepository.save(p1);
			patientRepository.save(p2);
			patientRepository.save(p3);
			List<Patient> patients = patientRepository.findAll();
			patients.forEach(p -> {
				System.out.println(p.toString());
			});
		};
	};
}