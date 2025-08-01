package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Appointment;
import com.example.demo.repo.AppointmentRepository;

@Service
public class AppointmentService {

	@Autowired
	AppointmentRepository ar;

	// Add
	public void AddAppointment(Appointment a) {

		ar.save(a);

	}

	// Delete
	public void DeleteAppointment(int aid) {

		ar.deleteById(aid);

	}

	// Get
	public Appointment GetAppointment(int aid) {

		return ar.findById(aid).get();

	}

	// DeleteAll
	public void DeleteAllAppointment() {

		ar.deleteAll();

	}

}
