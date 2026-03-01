package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entity.Registration;
import com.demo.exception.ResourceNotFoundException;
import com.demo.repository.RegistrationRepository;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationRestController {
	
	@Autowired
	private RegistrationRepository regRepo;
	
	@PostMapping
	public ResponseEntity<Registration>saveRegistration(@RequestBody Registration reg){
		Registration savedReg = regRepo.save(reg);
		return new ResponseEntity<>(savedReg, HttpStatus.CREATED);
		
	}
	
	@GetMapping
	public List<Registration> getRegistration(){
		List<Registration> findAllRegis = regRepo.findAll();
		return findAllRegis;
		
	}
	
	@GetMapping("/message")
	public String getMessage() {
		return "Hello-World";
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Registration> updateRegistration(@PathVariable long id,
			@RequestBody Registration registration
			){
		Registration save = regRepo.save(registration);
		return new ResponseEntity<>(save,HttpStatus.OK);
		
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteRegistrationById(
			@PathVariable long id){
		
		Registration registration = regRepo.findById(id).orElseThrow(
				()-> new ResourceNotFoundException("Record Not Found")
				);
		
		regRepo.deleteById(id);
		return new ResponseEntity<String>("Record not found with id: " + id, HttpStatus.OK);
		
		
	}
	

	

}
