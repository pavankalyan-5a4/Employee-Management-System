package com.pavan.Leave;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class InventoryService {

	@Autowired
	private InventoryRepository repository;
	
	//method to insert the data
	public Leave insert(Leave l) {
		return repository.save(l);
	}
	
	//method to read all leaves
	public List<Leave> readall() {
		return repository.findAll();
	}
	
	//method to read each leave by id
	public Leave readone(int id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("no leave letter with this id"));
	}
	
	//method to approve leave
	public Leave approve(int id) {
		return changeStatus(id,Leave.Status.APPROVED);
	}
	
	public Leave reject(int id) {
		return changeStatus(id,Leave.Status.REJECTED);
	}
	
	//method to change the leave status
	private Leave changeStatus(int id, Leave.Status status) {
		Leave lr= repository.findById(id).orElseThrow();
		lr.setStatus(status);
		return repository.save(lr);
	}
	
	
}
