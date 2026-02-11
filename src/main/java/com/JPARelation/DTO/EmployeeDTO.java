package com.JPARelation.DTO;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

	private String name;
	private AadharCardDTO aadhar;
	private PanCardDTO pancard;
	private List<AddressDTO> address;
	private List<ProjectDTO> projects;
	
	
}
