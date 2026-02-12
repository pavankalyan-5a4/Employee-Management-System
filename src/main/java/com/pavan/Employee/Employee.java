package com.pavan.Employee;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
	public enum role{ADMIN,EMPLOYEE}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	private int Eid;
	private String Ename;
	private String email;
	
	@Enumerated(EnumType.STRING)
	private role role;
	
	public int getEid() {
		return Eid;
	}
	public void setEid(int eid) {
		Eid = eid;
	}
	public String getEname() {
		return Ename;
	}
	public void setEname(String ename) {
		Ename = ename;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public role getRole() {
		return role;
	}
	public void setRole(role role) {
		this.role = role;
	}
	public Employee() {
		super();
	}
	public Employee(String ename, String email, role role) {
		super();
		Ename = ename;
		this.email = email;
		this.role = role;
	}
}
