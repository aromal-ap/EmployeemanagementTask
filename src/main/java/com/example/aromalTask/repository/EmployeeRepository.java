package com.example.aromalTask.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.aromalTask.entity.Department;
import com.example.aromalTask.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long>{

	long countByDepartment(Department department);
}
