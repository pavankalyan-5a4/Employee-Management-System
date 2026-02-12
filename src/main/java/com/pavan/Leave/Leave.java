package com.pavan.Leave;

import java.time.LocalDate;

import com.pavan.Employee.Employee;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Leave {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	private Employee employee;
	
	private LocalDate startdate;
	private LocalDate enddate;
	
	@Enumerated(EnumType.STRING)
	private LeaveType leavetype;
	
	@Enumerated(EnumType.STRING)
	private Status status;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Employee getEmployee() {
		return employee;
	}
	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
	public LocalDate getStartdate() {
		return startdate;
	}
	public void setStartdate(LocalDate startdate) {
		this.startdate = startdate;
	}
	public LocalDate getEnddate() {
		return enddate;
	}
	public void setEnddate(LocalDate enddate) {
		this.enddate = enddate;
	}
	public LeaveType getLeavetype() {
		return leavetype;
	}
	public void setLeavetype(LeaveType leavetype) {
		this.leavetype = leavetype;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status2) {
		this.status = status2;
	}
	public Leave() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Leave(Employee employee, LocalDate startdate, LocalDate enddate, LeaveType leavetype, Status status) {
		super();
		this.employee = employee;
		this.startdate = startdate;
		this.enddate = enddate;
		this.leavetype = leavetype;
		this.status = status;
	}
	
	

	public enum LeaveType { SICK, CASUAL, OTHER }
    public enum Status { PENDING, APPROVED, REJECTED}
}
