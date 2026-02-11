package com.JPARelation.service;

import java.util.List;

import com.JPARelation.DTO.EmployeeDTO;
import com.JPARelation.entity.Employee;

public interface EmployeeServices {

	Employee saveEmployeeData(EmployeeDTO dto);
	Employee getEmployeeById(Long id);
	List<Employee> getAllEmployee();
	String updateEmployeeData();
	String deleteEmployeeData(Long id);
	
}
