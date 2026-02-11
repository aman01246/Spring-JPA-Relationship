package com.JPARelation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.JPARelation.DTO.EmployeeDTO;
import com.JPARelation.entity.Employee;
import com.JPARelation.service.EmployeeServices;



@RestController
public class EmployeeController {

	@Autowired
	private EmployeeServices service;
	
	@PostMapping("/save")
	public Employee saveEmployeeDetails(@RequestBody EmployeeDTO dto) {

		Employee employee = service.saveEmployeeData(dto);
		
		return employee;
	}
	
	@GetMapping("/getById/{id}")
	public Employee fetchEmployeeById(@PathVariable Long id) {
		Employee employee = service.getEmployeeById(id);
		return employee;
	}
	
	@GetMapping("/getAll")
	public List<Employee> getAllEmployees() {
		return service.getAllEmployee();
	}
	
	
	@GetMapping("/deleteById/{id}")
	public String deleteById(@PathVariable Long id) {
		String data = service.deleteEmployeeData(id);
		return data;
	}
	
	
}
