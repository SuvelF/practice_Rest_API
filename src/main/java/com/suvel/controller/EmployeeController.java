package com.suvel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.suvel.binding.Employee;
import com.suvel.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService emplService;

	@PostMapping("/emplyee")
	public ResponseEntity<String> createEmpl(@RequestBody Employee emp){
		String status = emplService.upsert(emp);
		return new ResponseEntity<>(status, HttpStatus.OK);
	}
	
	@GetMapping("/employee/{eid}")
	public ResponseEntity<Employee> getEmp(@PathVariable Integer eid){
		  Employee emp = emplService.getById(eid);
		  return new ResponseEntity<>(emp, HttpStatus.OK);
	}
	
	@GetMapping("employees")
	public ResponseEntity<List<Employee>> getAllEmpl(){
		List<Employee> allEmp =emplService.getAllEmployee();
		return new ResponseEntity<>(allEmp, HttpStatus.OK);
	}
	
	@PutMapping("/emplyee")
	public ResponseEntity<String> updateEmpl(@RequestBody Employee emp){
		String status = emplService.upsert(emp);
		return new ResponseEntity<>(status, HttpStatus.OK);
	}
	
	@DeleteMapping("/employee/{eid}")
	public ResponseEntity<String> deleteEmp(@PathVariable Integer eid){
		  String status = emplService.deleteEmp(eid);
		  return new ResponseEntity<>(status, HttpStatus.OK);
	}
	
	
}
