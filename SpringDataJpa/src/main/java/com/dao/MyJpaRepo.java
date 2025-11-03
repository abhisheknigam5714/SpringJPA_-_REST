package com.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Employee;

public interface MyJpaRepo  extends JpaRepository<Employee, Integer>{

}
