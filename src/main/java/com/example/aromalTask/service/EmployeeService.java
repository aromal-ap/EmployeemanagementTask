package com.example.aromalTask.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.aromalTask.Dto.EmployeeDto;
import com.example.aromalTask.Dto.PaginatedResponse;
import com.example.aromalTask.Exception.InvalidRequestException;
import com.example.aromalTask.Exception.ResourceNotFoundException;
import com.example.aromalTask.entity.Department;
import com.example.aromalTask.entity.Employee;
import com.example.aromalTask.repository.DepartmentRepository;
import com.example.aromalTask.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	private static final int PAGE_SIZE=20;
	
	//create employee
	public Employee createEmployee(Employee employee) {
		
		if(employee.getDepartment() == null || employee.getDepartment().getId() == null) {
			
			throw new ResourceNotFoundException("Department Id is required to create a new employee");
		}
		
		Optional<Department> dept=departmentRepository.findById(employee.getDepartment().getId());
		if(dept.isPresent()) { 
			employee.setDepartment(dept.get());
		}else{
			throw new ResourceNotFoundException("Department not found with id :"+employee.getDepartment().getId());
		}
		
		if(employee.getReportingManager() !=null && employee.getReportingManager().getId() != null) {
			
			Optional<Employee> manager=employeeRepository.findById(employee.getReportingManager().getId());
			if(manager.isPresent()) {
				employee.setReportingManager(manager.get());
			}else {
				employee.setReportingManager(null);
			}
		}
		
		return employeeRepository.save(employee);
	}
	
	
	//updating employee(salary,department,address,roleOrTitle,yearlyBonusPercentage,reportingManager)
	public Employee updateEmployee(Long id,Employee updateData) {
		
		Optional<Employee> existingEmployee=employeeRepository.findById(id);
		
		if(existingEmployee.isEmpty()) {
			throw new ResourceNotFoundException("Employee not found with id :"+id);
		}
		
		Employee existing=existingEmployee.get();
		
		existing.setSalary(updateData.getSalary());
		existing.setAddress(updateData.getAddress());
		existing.setRoleOrTitle(updateData.getRoleOrTitle());
		existing.setYearlyBonusPercentage(updateData.getYearlyBonusPercentage());
		
		if(updateData.getDepartment() != null && updateData.getDepartment().getId() != null) {
			
			Department dept=departmentRepository.findById(updateData.getDepartment().getId())
					.orElseThrow( () -> new RuntimeException("Department not Found"));
			existing.setDepartment(dept);
		}
		
		if(updateData.getReportingManager() != null && updateData.getReportingManager().getId() != null) {
			
			Employee manager=employeeRepository.findById(updateData.getReportingManager().getId())
					.orElseThrow(()-> new ResourceNotFoundException("Manager not found with id: "+updateData.getReportingManager().getId()));
			existing.setReportingManager(manager);
		}
		return employeeRepository.save(existing);
	}
	
	//update employee department
	public Employee updateEmployeeDepartment(Long employeeId, Long departmentId) {
		
		Employee employee=employeeRepository.findById(employeeId)
				.orElseThrow(()-> new ResourceNotFoundException("Employee not found with id :"+employeeId));
		
		Department department=departmentRepository.findById(departmentId)
				.orElseThrow(()->new ResourceNotFoundException("Department not found with id :"+departmentId));
		
		employee.setDepartment(department);
		
		return employeeRepository.save(employee);
	}
	
	//fetch all employees
	public PaginatedResponse<Employee> getAllEmployees(int page){
		
		Page<Employee> employeePage=employeeRepository.findAll(PageRequest.of(page, PAGE_SIZE, Sort.by("id").ascending()));
		
		return new PaginatedResponse<>(
				employeePage.getContent(),
				employeePage.getNumber(),
				employeePage.getTotalPages(),
				employeePage.getTotalElements()
				);
	}
	
	//fetch employee id and name
	public PaginatedResponse<EmployeeDto> getAllEmployeeWithId(int page){
		
		
		Page<Employee> employee=employeeRepository.findAll(PageRequest.of(page, PAGE_SIZE, Sort.by("id").ascending()));
		
		List<EmployeeDto> employeeDto=new ArrayList<EmployeeDto>();
		
		for(Employee e:employee) {
			employeeDto.add(new EmployeeDto(e.getId(),e.getName()));
		}
		
		return new PaginatedResponse<>(
				employeeDto,
				employee.getNumber(),
				employee.getTotalPages(),
				employee.getTotalElements()
				);
	}
	
}
