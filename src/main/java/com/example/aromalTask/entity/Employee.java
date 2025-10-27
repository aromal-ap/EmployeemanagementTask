package com.example.aromalTask.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="employee")  
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Column(nullable = false)
	private String name;
	
	@Column(nullable = false)
	private LocalDate dateOfBirth;
	
	@Column(nullable = false)
	private Double salary;
	
	@ManyToOne
	@JoinColumn(name="department_id")
	@JsonIgnoreProperties({"employee", "departmentHead"})
	private Department department;
	
	private String address;
	private String roleOrTitle;
	
	@Column(nullable = false)
	private LocalDate joiningDate;
	private Double yearlyBonusPercentage;
	
	@ManyToOne
	@JoinColumn(name="reporting_manager_id")
	private Employee reportingManager;

		
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public Employee(Long id, LocalDate dateOfBirth, Double salary, Department department, String address,
			String roleOrTitle, LocalDate joiningDate, Double yearlyBonusPercentage, Employee reportingManager) {
		super();
		this.id = id;
		this.dateOfBirth = dateOfBirth;
		this.salary = salary;
		this.department = department;
		this.address = address;
		this.roleOrTitle = roleOrTitle;
		this.joiningDate = joiningDate;
		this.yearlyBonusPercentage = yearlyBonusPercentage;
		this.reportingManager = reportingManager;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getRoleOrTitle() {
		return roleOrTitle;
	}

	public void setRoleOrTitle(String roleOrTitle) {
		this.roleOrTitle = roleOrTitle;
	}

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}

	public Double getYearlyBonusPercentage() {
		return yearlyBonusPercentage;
	}

	public void setYearlyBonusPercentage(Double yearlyBonusPercentage) {
		this.yearlyBonusPercentage = yearlyBonusPercentage;
	}

	public Employee getReportingManager() {
		return reportingManager;
	}

	public void setReportingManager(Employee reportingManager) {
		this.reportingManager = reportingManager;
	}
	
	
	
}
