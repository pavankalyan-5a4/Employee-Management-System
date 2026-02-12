package com.pavan.Employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employees")
public class EmployeeInventoryController {

	@Autowired
	private EmployeeInventoryService service;
	
	//web service to insert the employee details
	@PostMapping("/insert")
	public Employee insert(@RequestBody Employee e){
	return service.insert(e);
	}
	
	
	//web service to read all the data
	@GetMapping("/readall")
	public List<Employee> readall(){
		return  service.readall();
	}
	
	@GetMapping("/read/{eno}")
	public Employee read(@PathVariable int eno) {
		return service.read(eno);
	}
	
}
