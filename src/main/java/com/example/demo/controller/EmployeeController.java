package com.example.demo.controller;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

	@Autowired
	EmployeeService empService;
	
	//save employee
	@PostMapping("/save")
	public ResponseEntity<String>save(@RequestBody Employee emp){
		empService.saveEmployee(emp);
		return new ResponseEntity<>("Employee Saved", HttpStatus.CREATED);
	}
	
	 //  Get All
    @GetMapping("/all")
    public ResponseEntity<List<Employee>> getAll() {
        return new ResponseEntity<>(empService.getAllEmployees(), HttpStatus.OK);
    }

    //  Search by Name (JPQL)
    @GetMapping("/byName/{name}")
    public ResponseEntity<List<Employee>> getByName(@PathVariable String name) {
        List<Employee> list = empService.getEmployeeByName(name);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    //  Update Name by ID (JPQL)
    @PutMapping("/updateName/{name}/{id}")
    public ResponseEntity<String> update(@PathVariable String name, @PathVariable int id) {
        int result = empService.updateEmployeeNameById(name, id);

        if(result > 0) {
            return new ResponseEntity<>("Updated Successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Update Failed", HttpStatus.NOT_FOUND);
        }
    }

    //  Delete by ID (JPQL)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        int result = empService.deleteEmployeeById(id);

        if(result > 0) {
            return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Delete Failed", HttpStatus.NOT_FOUND);
        }
    }
}
