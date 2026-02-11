package com.JPARelation.service.imp;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.JPARelation.DTO.AadharCardDTO;
import com.JPARelation.DTO.AddressDTO;
import com.JPARelation.DTO.EmployeeDTO;
import com.JPARelation.DTO.PanCardDTO;
import com.JPARelation.DTO.ProjectDTO;
import com.JPARelation.entity.AadharCard;
import com.JPARelation.entity.Address;
import com.JPARelation.entity.Employee;
import com.JPARelation.entity.PanCard;
import com.JPARelation.entity.Project;
import com.JPARelation.repository.EmployeeRepository;
import com.JPARelation.service.EmployeeServices;

@Service
public class EmployeeServiceImp implements EmployeeServices {

	private EmployeeRepository repo;

	public EmployeeServiceImp(EmployeeRepository repo) {
		this.repo = repo;
	}

	@Override
	public Employee saveEmployeeData(EmployeeDTO dto) {
		
		Employee emp = new Employee();
		emp.setName(dto.getName());
		
		AadharCardDTO aadharDto = dto.getAadhar();
		
		AadharCard aadhar = new AadharCard();
		aadhar.setName(aadharDto.getName());
		aadhar.setAge(aadharDto.getAge());
		aadhar.setAadharNumber(aadharDto.getAadharNumber());
		
		emp.setAadhar(aadhar);
		
		PanCardDTO pancardDto = dto.getPancard();
		PanCard card = new PanCard();
		card.setName(pancardDto.getName());
		card.setExpireDate(pancardDto.getExpireDate());
		card.setPancardNumber(pancardDto.getPancardNumber());
		
		emp.setPancard(card);
		
		List<AddressDTO> addressDto = dto.getAddress();
		List<Address> addressList = new ArrayList<>();
		for(AddressDTO addr:addressDto) {
			Address address = new Address();
			address.setCity(addr.getCity());
			address.setState(addr.getState());
			address.setCountry(addr.getCountry());
			address.setEmployee(emp);
			addressList.add(address);
		}
		emp.setAddress(addressList);
		
		
		List<ProjectDTO> projectsDto = dto.getProjects();
		List<Project> projectList = new ArrayList<>();
		for(ProjectDTO pro: projectsDto) {
			Project project = new Project();
			project.setProjectName(pro.getProjectName());
			project.setDuration(pro.getDuration());
			project.setEmployee(emp);
			projectList.add(project);
		}
		emp.setProjects(projectList);
		
		Employee employee = repo.save(emp);
		return employee;
	}

	@Override
	public Employee getEmployeeById(Long id) {

		Employee employee = repo.findById(id).orElseThrow(()-> new RuntimeException("Employee Not Found."));
		return employee;
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> list = repo.findAll();
		if(list.isEmpty()) {
			throw new RuntimeException("Data not found");
		}
		return list;
		
	}


	@Override
	public String deleteEmployeeData(Long id) {

		repo.findById(id).orElseThrow(()-> new RuntimeException("Employee Not Found."));
		repo.deleteById(id);
		return "Data Deleted Successfully";
		
	}

	@Override
	public String updateEmployeeData() {
		// TODO Auto-generated method stub
		return null;
	}

}
