package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.demo.model.Employee;
import com.demo.service.Employee_Service;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/api/emp")
public class Employee_Controller {
	
	private Employee_Service service;
	
	@Autowired
	public Employee_Controller(Employee_Service service) {
		this.service=service;
	}
	
	@PostMapping("/add") // http://localhost:7899/api/emp/add
	
	public ResponseEntity<Employee>  addEmployee(@Valid @RequestBody Employee emp)
	{
		Employee saved=service.addEmployee(emp);
		return new ResponseEntity<>(saved,HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}") //http://localhost:7899/api/emp/id
	public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long empid,
			@Valid @RequestBody Employee emp){
		Employee updated=service.updateEmployee(empid, emp);
		return ResponseEntity.ok(updated);
	}
	
	//fetching the record
	
	@GetMapping("/{id}") //htps:localhost:7899/api/emp/id
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long empid){
		Employee fetched=service.getEmployeeById(empid);
		return ResponseEntity.ok(fetched);
	}
	
	//delete employee
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable("id") Long empid){
		service.deleteEmployeeById(empid);
		return ResponseEntity.noContent().build();
	}
	
	//list of employees
	@GetMapping("/getall") //http:localhost:7899/api/emp/getall
	public ResponseEntity<List<Employee>> getAllEmployee(){
		List<Employee> li=service.getAllEmployee();
		return ResponseEntity.ok(li);
	}
	
	
	
	
	
	

}
