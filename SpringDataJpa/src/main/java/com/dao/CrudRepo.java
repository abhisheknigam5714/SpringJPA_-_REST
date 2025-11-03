package com.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.entity.Employee;

@Repository
public interface CrudRepo  extends CrudRepository<Employee, Integer>{

	
	
	List<Employee> findByName(String name);
	
	Optional<Employee> findById(int id);
	
	
}
