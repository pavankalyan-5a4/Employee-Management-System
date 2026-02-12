package com.pavan.Employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface EmployeeInventoryRepository extends JpaRepository<Employee, Integer> {
	//jpa will write all the code for you in this layer

}
