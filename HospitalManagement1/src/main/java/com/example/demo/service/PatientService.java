package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.demo.entity.Patient;

import com.example.demo.repo.PatientRepository;

@Service
public class PatientService {

	@Autowired
	PatientRepository pr;

	// Add
	public void AddPatient(Patient p) {

		pr.save(p);

	}

	// Delete
	public void DeletePatient(int aid) {

		pr.deleteById(aid);

	}

	// Get
	public Patient GetPatient(int aid) {

		return pr.findById(aid).get();

	}

	// DeleteAll
	public void DeleteAllPatient() {

		pr.deleteAll();

	}
	
}
