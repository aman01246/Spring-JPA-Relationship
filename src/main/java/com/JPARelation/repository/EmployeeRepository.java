package com.JPARelation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.JPARelation.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	

}
