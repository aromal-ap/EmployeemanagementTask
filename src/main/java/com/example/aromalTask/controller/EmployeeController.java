package com.example.aromalTask.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.aromalTask.Dto.EmployeeDto;
import com.example.aromalTask.Dto.PaginatedResponse;
import com.example.aromalTask.Exception.InvalidRequestException;
import com.example.aromalTask.entity.Employee;
import com.example.aromalTask.service.EmployeeService;

@RestController
@RequestMapping("/ems/employees")
public class EmployeeController {

   @Autowired
   private EmployeeService employeeService;
   
   //create employee
   @PostMapping
   public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
       Employee newEmployee = employeeService.createEmployee(employee);
       return new ResponseEntity<>(newEmployee, HttpStatus.CREATED);
   }

   //update employee details
   @PatchMapping("/{id}")
   public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
	   
	   Employee updated=employeeService.updateEmployee(id, employee);
	   return ResponseEntity.ok(updated);
   }
   
   //update employee department
   @PutMapping("/{employeeId}/department/{departmentId}")
   public ResponseEntity<Employee> updateEmployeeDepartment(@PathVariable Long employeeId,@PathVariable Long departmentId){
	   
	   Employee updatedEmployee=employeeService.updateEmployeeDepartment(employeeId, departmentId);
	   
	   return ResponseEntity.ok(updatedEmployee);
   }
   
   //fetch all employees
   @GetMapping
   public ResponseEntity<PaginatedResponse<Employee>> getAllEmployees(@RequestParam(defaultValue = "0") int page){
	   
	   PaginatedResponse<Employee> employees=employeeService.getAllEmployees(page);
	   return ResponseEntity.ok(employees);
   }
   
   //fetch all employees and their id
   @GetMapping("/lookup")
   public ResponseEntity<PaginatedResponse<EmployeeDto>> getAllEmployeeWithId(
		                                           @RequestParam(defaultValue = "0")int page,
		                                           @RequestParam(required = false)String lookup){
	   
	   if(lookup.equalsIgnoreCase("true")) {
		   PaginatedResponse<EmployeeDto> employeeDto=employeeService.getAllEmployeeWithId(page);
		   return ResponseEntity.ok(employeeDto);
	   }
	   else {
		   throw new InvalidRequestException("Use ?lookup=true to fetch employee names and IDs.");
	   }
   }
}
