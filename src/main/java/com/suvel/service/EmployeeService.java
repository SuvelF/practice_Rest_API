package com.suvel.service;

import java.util.List;

import com.suvel.binding.Employee;

public interface EmployeeService {

	
	public String upsert(Employee emp);
	
	public Employee getById(Integer id);
	
	
	public List<Employee> getAllEmployee();
	
	public String deleteEmp(Integer id);
	
}
