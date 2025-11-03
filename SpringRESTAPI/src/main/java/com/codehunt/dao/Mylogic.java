package com.codehunt.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codehunt.entity.EmployeeEntity;

@Repository
public interface Mylogic  extends JpaRepository<EmployeeEntity, Integer>{

}
