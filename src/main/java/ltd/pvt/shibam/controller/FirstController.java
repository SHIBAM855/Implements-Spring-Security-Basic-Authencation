package ltd.pvt.shibam.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ltd.pvt.shibam.Entity.Student;

@RestController
public class FirstController {

	List<Student>studentList=new ArrayList<>(List.of(
			new Student(1,"Shibam",65),
			new Student(2,"Sujay", 60)));
	
	@GetMapping("/")
	public String sayHello() {
		return "Hello";
	}
	
	@GetMapping("/student")
	public List<Student> getStudents() {
		return studentList;
	}
	
	@PostMapping("/add")
	public Student addStudent(@RequestBody Student student) {
		
	  studentList.add(student);
	  return student;
	}
}
