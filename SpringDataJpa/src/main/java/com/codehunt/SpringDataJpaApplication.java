package com.codehunt;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.dao.CrudRepo;
import com.dao.MyJpaRepo;
import com.entity.Employee;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.dao")
@EntityScan(basePackages = "com.entity")
public class SpringDataJpaApplication {

    private final MyJpaRepo myJpaRepo;

    SpringDataJpaApplication(MyJpaRepo myJpaRepo) {
        this.myJpaRepo = myJpaRepo;
    }

	public static void main(String[] args) {
		ConfigurableApplicationContext ac = SpringApplication.run(SpringDataJpaApplication.class, args);
		
		System.out.println("hello");
		
	//	CrudRepo bean = ac.getBean(CrudRepo.class);
	
		
		MyJpaRepo bean = ac.getBean(MyJpaRepo.class);
		
		
	//	Employee employee = new Employee(16,"mohan");
		
		//bean.save(employee);
		//System.out.println("employee saved");
//		
//		Optional<Employee> byId =bean.findById(16);
//		
//		if(byId.isPresent()) {
//			Employee employee2 = byId.get();
//			employee2.setName("bhagwan");
//			employee.setId(16);
//			
//			bean.save(employee2);
//			System.out.println("data is updated");
//		}
		
//		
//		
//	Optional<Employee> byId = bean.findById(0);
//	if(byId.isPresent()) {
//		Employee  emp= byId.get();
//		emp.setName("Nigam ji");
//		
//		bean.save(emp);
//		System.out.println("data upadated again");
//	}
//		
//		List<Employee> all = bean.findAll(Sort.by("id").ascending());
//	for(Employee emp:all) {
//		System.out.println(all);
//		
		
		Page<Employee> all = bean.findAll(PageRequest.of(0, 1));
		List<Employee> content = all.getContent();
		for (Employee employee : content) {
			System.out.println(employee.toString());
			
		}
		System.out.println(all.getTotalElements());
		
		
		
	}
	
	
	

	
		
		
		
		
	}


