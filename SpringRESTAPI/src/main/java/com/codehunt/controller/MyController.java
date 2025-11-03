package com.codehunt.controller;

import java.util.List;
import java.util.Map;

import org.hibernate.internal.build.AllowSysOut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity.BodyBuilder;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import com.codehunt.dao.Mylogic;
import com.codehunt.employeedto.Employee;
import com.codehunt.service.MyService;


@Controller
public class MyController {

    private final Mylogic mylogic;
	@Autowired
	private MyService ms;


    MyController(Mylogic mylogic) {
        this.mylogic = mylogic;
    }
	
	
	@ResponseBody
	@GetMapping("readsales")
	public String get() {
		return ms.testread();
		
	}
	

	@ResponseBody
	@PostMapping("insert")
	public ResponseEntity<String> insert(@RequestBody Employee emp) {
		String result = ms.save();
	if(result=="success") {
		return new ResponseEntity<>(result,HttpStatus.CREATED);
	}
	
	else {
	return  new ResponseEntity<>(result,HttpStatus.BAD_REQUEST);
	}
		
	
	
	
	}
	@ResponseBody
	@GetMapping("read")
	public List<Employee> read() {
		List<Employee> list = ms.read();
		return list;
	}
	
	@ResponseBody
	@DeleteMapping("delete/{id}")
	public String delete( @PathVariable int id) {
		System.out.println(id);
		return "success";
	}
	
	@ResponseBody
	@PutMapping("update/{id}")
	public ResponseEntity<String> fullupdate(@PathVariable int id, @RequestBody Employee emp) {
		String result = ms.fullupdate(id, emp);
		
		return  new ResponseEntity<>(result,HttpStatus.OK);
		
	}
	
	
}
