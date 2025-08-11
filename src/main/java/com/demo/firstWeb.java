package com.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import java.util.stream.Collectors;

@RestController
public class firstWeb {
@GetMapping(value="/get")
	public String get() {
		return ("Hello World");
	}
@GetMapping(value="/name")
	public String name() {
		return ("Suneka");
	}
@GetMapping(value="/age")
	public int age() {
		return 28;
	}
@GetMapping(value="/getvalue/{a}")
	public String gets(@PathVariable String a) {
		return "Hello "+a;
	}
@GetMapping(value="/findMax/{a}/{b}")
	public int max(@PathVariable int a, @PathVariable int b) {
	 if(a>b) {
		 return a;
	 }else {
		 return b;
	 }
	}
@GetMapping(value="/getName")	
	public String value(@RequestParam String a, @RequestParam String b) {
		if(a.equalsIgnoreCase("suneka")&&b.equalsIgnoreCase("sun@123")) {
			return "Login Successful";
		}else {
			return "Invaild attempt";
		}
	}
@GetMapping(value="/getNumber/")	
	public String values(@RequestParam int a) {
		if(a>=35 && a<=100) {
			return "Pass";
		}else {
			return "Fail";
		}
	}
@GetMapping(value="/getChar/")
	public char ch(@RequestParam String a) {
		return a.charAt(a.length()-1);
	}
@GetMapping(value="/student/{a}")
	public String stu(@PathVariable int a, @RequestParam String b) {
		return "Student ID: "+a+", Student Name: "+b;
	}
@GetMapping(value="/login/{password}")
	public String login(@RequestParam String email, @PathVariable String password) {
		if(email.equalsIgnoreCase("suneka.vasan@gmail.com")&&password.equalsIgnoreCase("sun@123")) {
			return "Login Successful";
		}else {
			return "Incorrect Email or Password";
		}
	}
@PostMapping(value="/employee")
	public Integer printValue(@RequestBody List<Employee> E) {
		return E.stream().map(x->x.getSalary()).min(Comparable::compareTo).get();
	}
@PostMapping(value="/employees")
	public Employee printValues(@RequestBody List<Employee> E) {
		return E.stream().max(Comparator.comparing(e->e.getSalary())).get();
	}
@PostMapping(value="/maxSalary")
	public Integer maxSalary(@RequestBody List<Employee> E) {
		return E.stream().map(x->x.getSalary()).sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
	}
@PostMapping(value="/anyMatch/{n}/{i}")
	public String anymat(@RequestBody List<Employee> E, @PathVariable String n, @PathVariable Integer i) {
		boolean f=E.stream().anyMatch(x->x.getName().equalsIgnoreCase(n)&& x.getId()==(i));
//		return f ? "Match found" : "Match not found";
		if(f==true) {
			return "Match found";
		}else {
			return "Match not found";
		}
	}
@PostMapping(value="/anyMatchs")
public boolean anymatch(@RequestBody List<Employee> E) {
	return E.stream().map(x->x.getName()).anyMatch(x->x.equalsIgnoreCase("Suneka"));
}
@PostMapping(value="/twoways/{n}/{i}")
public String twoways(@PathVariable String n, @PathVariable int i,
		@RequestBody List<Employee> e1) {
	for(Employee emp : e1) {
		if (emp.getName().equalsIgnoreCase(n) && emp.getId()==i) {
			return "id & name is correct";
		}
	}
	return "incorrect";
}
@PostMapping(value="pathparam/{name}/")
public String pathParam(@RequestBody List<Employee> E, @PathVariable String name, @RequestParam int id) {
	boolean f=E.stream().anyMatch(x->x.getName().equalsIgnoreCase(name)&& x.getId()==id);
	return f ? "Match founded" : "Match not found";
}
@PostMapping(value="/evenSalary")
public List<Integer> EvenSalary(@RequestBody List<Employee> E){
	List<Integer>li=new ArrayList<>();
	for(Employee x: E) {
		if(x.getSalary()%2==0) {
			li.add(x.getSalary());
		}
	}
	return li;
}
@PostMapping(value="evenId")
public Map<Integer,String>evenId(@RequestBody List<Employee> E) {
	Map<Integer,String>ma=E.stream().collect(Collectors.toMap(Employee::getId, Employee::getName));
	return ma;	
}

@GetMapping(value="/primeNumber/{number}")
	public String primeNumber(@PathVariable int number) {
		if(number<=1) {
			return number+" is not a prime number";
		}
		for(int i=2;i<=number/2;i++) {
			if(number%i==0) {
				return number+ " is not a prime number";
			}
		}return number +" is a prime number";
	}
}