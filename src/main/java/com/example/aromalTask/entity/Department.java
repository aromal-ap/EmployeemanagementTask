package com.example.aromalTask.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="department")
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true)
	private String name;
	@Column(nullable = false)
	private LocalDate creationDate;
	
	@OneToOne
	@JoinColumn(name="department_head_id")
	@JsonIgnoreProperties({"department", "reportingManager"})
	private Employee departmentHead;
	
	@OneToMany(mappedBy = "department")
	@JsonIgnoreProperties("department")
	private List<Employee> employee = new ArrayList<Employee>();
	
	
	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Department(Long id, String name, LocalDate creationDate, Employee departmentHead, List<Employee> employee) {
		super();
		this.id = id;
		this.name = name;
		this.creationDate = creationDate;
		this.departmentHead = departmentHead;
		this.employee = employee;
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

	public LocalDate getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(LocalDate creationDate) {
		this.creationDate = creationDate;
	}

	public Employee getDepartmentHead() {
		return departmentHead;
	}

	public void setDepartmentHead(Employee departmentHead) {
		this.departmentHead = departmentHead;
	}

    public List<Employee> getEmployee() {
    	return employee; 
    }
	public void setEmployee(List<Employee> employee) {
		this.employee = employee;
    }
	
}
