package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Doctor;
import com.example.demo.repo.DoctorRepository;

@Service
public class DoctorService {

	@Autowired
	DoctorRepository dr;

	// Add
	public void AddDoctor(Doctor a) {

		dr.save(a);

	}

	// Delete
	public void DeleteDoctor(int aid) {

		dr.deleteById(aid);

	}

	// Get
	public Doctor GetDoctor(int aid) {

		return dr.findById(aid).get();

	}

	// DeleteAll
	public void DeleteAllDoctor() {

		dr.deleteAll();

	}
}
