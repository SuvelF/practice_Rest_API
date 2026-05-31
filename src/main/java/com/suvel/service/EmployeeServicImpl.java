package com.suvel.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.suvel.binding.Employee;
import com.suvel.repo.EmployeeRepo;

@Service
public class EmployeeServicImpl implements EmployeeService{

	@Autowired
	private EmployeeRepo empRepo;
	
	@Override
	public String upsert(Employee emp) {
		
		empRepo.save(emp);
		
		return "success";
	}

	@Override
	public Employee getById(Integer id) {
		
		Optional<Employee> findById = empRepo.findById(id);
		
		if(findById.isPresent()) {
			return findById.get();
		}
		return null;
	}

	@Override
	public List<Employee> getAllEmployee() {
		
		return empRepo.findAll();
	}

	@Override
	public String deleteEmp(Integer id) {
		
		if(empRepo.existsById(id)) {
			empRepo.deleteById(id);
			return "Delete Success";
		}
		else {
			return "No Record Found";
		}
		
	}

}
