package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
import com.example.demo.repo.EmployeeRepository;

import jakarta.transaction.Transactional;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository empRepo;
	
	//save
	public Employee saveEmployee(Employee emp)
	{
		return empRepo.save(emp);
	}
	
	//Get All
	public List<Employee>getAllEmployees() {
        return empRepo.findAll();
    }
	
	  // Search by Name (JPQL)
    public List<Employee> getEmployeeByName(String name) {
        return empRepo.getEmployeeByName(name);
    }

    // Update (JPQL)
    @Transactional
    public int updateEmployeeNameById(String name, int id) {
        return empRepo.updateEmployeeNameById(name, id);
    }

    // Delete (JPQL)
    @Transactional
    public int deleteEmployeeById(int id) {
        return empRepo.deleteEmployeeById(id);
    }
}
