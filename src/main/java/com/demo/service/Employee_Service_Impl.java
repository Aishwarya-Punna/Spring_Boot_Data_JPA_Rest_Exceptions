package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.stereotype.Service;

import com.demo.dao.Employee_Dao;
import com.demo.exceptions.Resource_Not_Found_Exception;
import com.demo.model.Employee;

@Service
public class Employee_Service_Impl implements Employee_Service{
	
	private Employee_Dao dao;
	
	@Autowired
	public Employee_Service_Impl(Employee_Dao dao) {
		this.dao=dao;
	}
	
	
	@Override
	public Employee addEmployee(Employee emp) {
		// TODO Auto-generated method stub
		return dao.save(emp);
	}

	
	
	@Override
	public Employee updateEmployee(Long empid, Employee emp) {
		Employee exist  =dao.findById(empid).orElseThrow(
				()-> new Resource_Not_Found_Exception("employee not found : "+empid)
				);
		
		exist.setEmpname(emp.getEmpname());
		exist.setEmpsal(emp.getEmpsal());
		exist.setEmpadd(emp.getEmpadd());
		
		return dao.save(exist);
	}

	@Override
	public Employee getEmployeeById(Long empid) {
		// TODO Auto-generated method stub
		return dao.findById(empid).get() ;
	}

	@Override
	public void deleteEmployeeById(Long empid) {
		// TODO Auto-generated method stub
		dao.deleteById(empid);
	}

	@Override
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

}
