package com.example.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<com.example.hospital.entity.Patient, Long> {	

}
