package com.DemoSpringBootUpdated;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController  //--> @RestController is used to send the data from client to controller
public class DemoController {

	@GetMapping("/a")
	public String getHi() {
		return "Hello";
	}
	
	@PostMapping("/b")
	public String m1(@RequestParam String name) {
		System.out.println(name);
		return name;
	}
	
	@PostMapping("/create")
	public String createEmployee(@RequestBody Employee e) {
		System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary());
//		System.out.println(e.getProject());
//		System.out.println(e.getSkills());
		return e.getId()+" "+e.getName()+" "+e.getSalary();
	}

	@PostMapping("/mobile")
	public String createMobile(@RequestBody Mobile m) {
		System.out.println(m.getApp());
		return m.getBrand()+" "+m.getPrice();
	}
	
	@GetMapping("/getemp")
	public Employee getEmployee() {
		Employee e = new Employee();
		e.setId(1);
		e.setName("Babluu");
		e.setSalary(45000);
		e.setProject(List.of("AAA", "BBB", "CCC","DDD"));
		Map<String,String> m =new HashMap();
		m.put("1", "Java");
		m.put("2","Spring");
		m.put("3", "MVC");
		e.setSkills(m);
		return e;
	}
	
	@GetMapping("/getapp")
	public App getApp() {
		App a = new App();
		a.setName("Whatsapp");
		a.setVersion("9.0.3");
		
		User u1 = new User();
		u1.setName("Vivek");
		u1.setEmail("vivek@gmail.com");
		
		User u2 = new User();
		u2.setName("Raju");
		u2.setEmail("raju@gmail.com");
		
		Map<String, User> users = new HashMap<>();
		users.put("u1", u1);
		users.put("u2", u2);
		
		a.setUser(users);
		
		return a;
		
	}
}
