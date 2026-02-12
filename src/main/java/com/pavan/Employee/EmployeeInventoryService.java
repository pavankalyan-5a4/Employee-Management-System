package com.pavan.Employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeInventoryService {

	@Autowired
	private EmployeeInventoryRepository repository;
	
	//method to insert employee details
	public Employee insert(Employee e) {
		Employee e1= repository.save(e);
		return e1; 
	}
	
	//method read all data
	public List<Employee> readall() {
		List<Employee> all =repository.findAll();
		return all;
	}
	
	//method read details by id
	public Employee read(int id) {
	    return repository.findById(id)
	               .orElseThrow(() -> new RuntimeException("No employee with id " + id));
	}

	}
