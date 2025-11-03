package com.codehunt.service;

import java.util.ArrayList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codehunt.dao.Mylogic;
import com.codehunt.employeedto.Employee;
@Service
public class MyService {
	private static List<Employee> arrayList= null;
	@Autowired
	private Mylogic logic;
	
	static {
		 arrayList = new ArrayList<Employee>();
		Employee employee1 = new Employee(1,"abhishek");
		Employee employee2 = new Employee(2,"abhishek");
		Employee employee3 = new Employee(3,"abhishek");
		arrayList.add(employee3);
		arrayList.add(employee2);
		arrayList.add(employee1);


		
	}
	
	public String save() {
		return "success";
	}
	
	public Map<Integer, Integer> sales() {
		HashMap<Integer, Integer> hashMap = new HashMap<Integer,Integer>();
		
		hashMap.put(1996, 10);
		hashMap.put(1997, 20);

		hashMap.put(1998, 30);
		hashMap.put(1999, 40);
		return hashMap;
	}
	
	public String testread() {
		return "finallu you are doing great";
	}
	
	public List<Employee> read() {
		return arrayList;
	}

	
	public String fullupdate(int id ,Employee emp) {
		int index=0;
		String check="NOT_FOUND";
		for(Employee emp1:arrayList) {
			if(emp1.getId()==id) {
			
				arrayList.set(index, emp);
				check="updated";
				break;
			}
			index++;
		}
		return check;
	}
}
