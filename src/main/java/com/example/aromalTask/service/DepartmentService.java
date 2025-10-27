package com.example.aromalTask.service;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.aromalTask.Dto.PaginatedResponse;
import com.example.aromalTask.Exception.InvalidRequestException;
import com.example.aromalTask.Exception.ResourceNotFoundException;
import com.example.aromalTask.entity.Department;
import com.example.aromalTask.entity.Employee;
import com.example.aromalTask.repository.DepartmentRepository;
import com.example.aromalTask.repository.EmployeeRepository;

@Service
public class DepartmentService {

	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	private static final int PAGE_SIZE=20;
	
	//create department
	public Department addDepartment(Department department) {
		
		if(department.getDepartmentHead() != null && department.getDepartmentHead().getId() != null) {
			Optional<Employee> deptHead=employeeRepository.findById(department.getDepartmentHead().getId());
			
			if(deptHead.isPresent()) {
				department.setDepartmentHead(deptHead.get());
			}else {
				department.setDepartmentHead(null);
			}
		}
		if(department.getCreationDate() == null) {
			department.setCreationDate(LocalDate.now());
		}
		return departmentRepository.save(department);
	}
	
	//update department
	public Department updateDepartment(Long id, Department updateDept) {
		
		Optional<Department> dept=departmentRepository.findById(id);
		if(dept.isEmpty()) {
			throw new ResourceNotFoundException("Department not found with id :"+id);
		}
		
		Department existingDept=dept.get();
		
		existingDept.setName(updateDept.getName());
		
		if(updateDept.getDepartmentHead() != null && updateDept.getDepartmentHead().getId() != null) {
			
			Optional<Employee> head=employeeRepository.findById(updateDept.getDepartmentHead().getId());
			
			if(head.isEmpty()) {
				throw new ResourceNotFoundException("Department head not found with id :"+updateDept.getDepartmentHead().getId());
			}
			existingDept.setDepartmentHead(head.get());
		}
		
		return departmentRepository.save(existingDept);
	}
	
	
	//delete department if no user is assigned
	public String deleteDepartment(Long departmentId) {
		Optional<Department> dept=departmentRepository.findById(departmentId);
		
		if(dept.isEmpty()) {
			throw new ResourceNotFoundException("Department not found with id :"+departmentId);
		}
		
		Department existingDept=dept.get();
		
		long employeeCount=employeeRepository.countByDepartment(existingDept);
		
		if(employeeCount > 0) {
			throw new InvalidRequestException("Cannot delete the department. There are "+employeeCount+" employees assigned to the department");
		}
		departmentRepository.deleteById(existingDept.getId());
		
		return "Department deleted successfully (ID: " + departmentId +")";
	}
	
	//fetch all departments
	public PaginatedResponse<Department> getAllDepartments(int page){
		
		Page<Department> departmentPage=departmentRepository.findAll(PageRequest.of(page, PAGE_SIZE, Sort.by("id").ascending()));
		
		for(Department d: departmentPage.getContent()) {
			d.setEmployee(null);
		}
		return new PaginatedResponse<>(
				departmentPage.getContent(),
				departmentPage.getNumber(),
				departmentPage.getTotalPages(),
				departmentPage.getTotalElements()
				);
	}
	
	//fetching departments along with the list of employees belong to that department
	public PaginatedResponse<Department> getAllDepartmentsWithEmployees(int page,String expand){
		
		Page<Department> departmentPage=departmentRepository.findAll(PageRequest.of(page, PAGE_SIZE, Sort.by("id").ascending()));
		/*
		 * if(expand == null || !expand.equalsIgnoreCase("employee")) {
		 * 
		 * // throw new RuntimeException("Wrong expand value");
		 * 
		 * for(Department d:departmentPage.getContent()) { d.setEmployee(null); } }
		 */
		return new PaginatedResponse<>(
				departmentPage.getContent(),
				departmentPage.getNumber(),
				departmentPage.getTotalPages(),
				departmentPage.getTotalElements()
				);
	}
}
