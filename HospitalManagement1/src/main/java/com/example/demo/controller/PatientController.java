package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Patient;
import com.example.demo.service.PatientService;

@RestController
public class PatientController {

	@Autowired
	PatientService ps;
	
	@PostMapping("patient")
	String AddPatient(@RequestBody Patient p) {
		
		ps.AddPatient(p);
		
		return "Patient Added to the DB with patient name : " + p.getName() ;
	}
	
	@GetMapping("patient/{pid}")
	Patient GetPatient(@PathVariable int pid){
		
	  return 	ps.GetPatient(pid);
	}
	
	@DeleteMapping("patient/{pid}")
	String DeletePAtient(@PathVariable int pid) {
		
		ps.DeletePatient(pid);
		
		return "PAtient Deleted From DB with ID : " + pid;
		
	}
	
	//DeleteALL
	@DeleteMapping("patient")
	String DeleteAllPatient(){
		
		ps.DeleteAllPatient();
		
		return "All Patient Deleted From DB";
	}
}
