package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	// Search by name
	@Query("select e from Employee e where e.name=:n")
	 List<Employee> getEmployeeByName(@Param("n") String name);

	 // Update name by id
    @Modifying
    @Query("update Employee e set e.name=:n where e.id=:i")
    int updateEmployeeNameById(@Param("n") String name, @Param("i") int id);

    //  Delete by id
    @Modifying
    @Query("delete from Employee e where e.id=:i")
    int deleteEmployeeById(@Param("i") int id);
}
