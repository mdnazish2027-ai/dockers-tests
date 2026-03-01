package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demo.dto.RegistrationDto;
import com.demo.entity.Registration;
import com.demo.service.RegistrationService;



@Controller
public class RegistrationController {
	
	@Autowired
	private RegistrationService registrationService;
	
//	@Autowired
//	private EmailService emailService;
	
	
	
	//http://localhost:8080/viewReg
	
	@RequestMapping("/viewReg")
	public String viewRegistration() {
		return "add_registration";
	}
	
	//http://localhost:8080/saveReg
//	@RequestMapping("/saveReg")
//	public String addRegistration(Registration registration,ModelMap model) {
//		registrationService.addRegistration(registration);
//		model.addAttribute("msg", "Record is saved!!");
//		return "add_registration";
//		
//	}
	
	//http://localhost:8080/saveReg
	@RequestMapping("/saveReg")
	public String addRegistration(@ModelAttribute RegistrationDto registrationDto,ModelMap model) {
		Registration registration = new Registration();
		registration.setName(registrationDto.getName());
		registration.setEmail(registrationDto.getEmail());
		registration.setMobile(registrationDto.getMobile());
		
		registrationService.addRegistration(registration);
//		emailService.sendEmail(registration.getEmail(), "Test Message", "Welcome To Testing");
		model.addAttribute("msg", "Record is saved!!");
		return "add_registration";
		
	}
	
	@RequestMapping("/allReg")
	public String getRegistrations(ModelMap model) {
		List<Registration> registrations = registrationService.getRegistrations();
		model.addAttribute("registrations", registrations);
		return "all_registrations";
	}
	
	@RequestMapping("/delete")
	public String deleteRegistration(@RequestParam long id, ModelMap model) {
		registrationService.deleteRegistration(id);
		List<Registration> registrations = registrationService.getRegistrations();
		model.addAttribute("registrations", registrations);
		return "all_registrations";
	}
	
	@RequestMapping("/getById")
	public String getRegistrationById(@RequestParam long id, ModelMap model) {
		Registration registration = registrationService.getRegById(id);
		model.addAttribute("registration", registration);
		return "update-registration";
		
	}
	
	@RequestMapping("/updateReg")
	public String updateReg(RegistrationDto dto, ModelMap model) {
		
		Registration registration = new Registration();
		registration.setId(dto.getId());
		registration.setName(dto.getName());
		registration.setEmail(dto.getEmail());
		registration.setMobile(dto.getMobile());
		
		registrationService.updateRegistration(registration);
		
		List<Registration> registrations = registrationService.getRegistrations();
		model.addAttribute("registrations", registrations);
		return "all_registrations";
	}
	


}
