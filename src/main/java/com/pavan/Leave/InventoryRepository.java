package com.pavan.Leave;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<Leave,Integer>{
	List<Leave> findbyEmployeeId(Integer id);

}
