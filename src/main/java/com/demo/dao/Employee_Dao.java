package com.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.model.Employee;

@Repository

public interface Employee_Dao extends JpaRepository<Employee, Long> {
	
	

}
