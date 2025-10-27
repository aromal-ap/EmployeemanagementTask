package com.example.aromalTask.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.aromalTask.Dto.PaginatedResponse;
import com.example.aromalTask.Exception.InvalidRequestException;
import com.example.aromalTask.entity.Department;
import com.example.aromalTask.service.DepartmentService;

@RestController
@RequestMapping("/ems/departments")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;
	
	//create department
	@PostMapping
	public ResponseEntity<Department> addDepartment(@RequestBody Department department){
		
		Department dept=departmentService.addDepartment(department);
		
		return new ResponseEntity<>(dept,HttpStatus.CREATED);
	}
	
	//update department
	@PatchMapping("/{id}")
	public ResponseEntity<Department> updateDepartment(@PathVariable Long id,@RequestBody Department dept){
		
		Department updatedDept=departmentService.updateDepartment(id, dept);
		
		return new ResponseEntity<>(updatedDept,HttpStatus.OK);
	}
	
	//delete department if no employee is assigned
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteDepartment(@PathVariable Long id){
		
		try {
			String response=departmentService.deleteDepartment(id);
			return ResponseEntity.ok(response);
		}catch(RuntimeException ex){
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
		}
	}
	
	//fetching all departments
	@GetMapping
	public ResponseEntity<PaginatedResponse<Department>> getAllDepartments(@RequestParam(defaultValue = "0") int page){
		
		PaginatedResponse<Department> departments=departmentService.getAllDepartments(page);
		
		return ResponseEntity.ok(departments);
	}
	
	//fetching departments along with the list of employees belong to that department
	@GetMapping("/expand")
	public ResponseEntity<PaginatedResponse<Department>> getAllDepartmentsWithEmployees(
			                       @RequestParam(defaultValue = "0") int page,
			                       @RequestParam(required = false) String expand){
		if(expand.equalsIgnoreCase("employee")) {
	     	
			PaginatedResponse<Department> departments=departmentService.getAllDepartmentsWithEmployees(page, expand);
		    return ResponseEntity.ok(departments);
		}else {
			throw new InvalidRequestException("Use ?expand=employee to fetch department with employees details.");
		}
	}
}
