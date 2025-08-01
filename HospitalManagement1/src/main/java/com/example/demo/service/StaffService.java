package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.demo.entity.Staff;

import com.example.demo.repo.StaffRepository;

@Service
public class StaffService {

	@Autowired
	StaffRepository sr;

	// Add
	public void AddStaff(Staff s) {

		sr.save(s);

	}

	// Delete
	public void DeleteStaff(int aid) {

		sr.deleteById(aid);

	}

	// Get
	public Staff GetStaff(int aid) {

		return sr.findById(aid).get();

	}

	// DeleteAll
	public void DeleteAllStaff() {

		sr.deleteAll();

	}

}
