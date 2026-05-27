package com.DB.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.DB.project.entity.StudentEntity;
import com.DB.project.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
public class studentController {

	
	private final StudentService service;
	
	@Autowired
	public studentController(StudentService service) {
	this.service=service;
	}
	
	
	@PostMapping()
     public ResponseEntity createStudent(@Valid @RequestBody StudentEntity studententity) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.createStudent(studententity));
    	 
     }
	@GetMapping()
	public ResponseEntity<List<StudentEntity>> getAll(){
		return ResponseEntity.ok(service.getAllStudents());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity getById(@PathVariable Long id) {
		return  ResponseEntity.ok(service.getById(id));
	}
	
	@GetMapping("/department/{department}")
	public ResponseEntity <List<StudentEntity>> getByDepartment(@PathVariable  String department){
		return ResponseEntity.ok(service.getByDepartment(department));
	}
	@GetMapping("/search/{search}")
	public ResponseEntity<List<StudentEntity>> search(@RequestParam String keyword){
		return ResponseEntity.ok(service.search(keyword));
		
	}
	@GetMapping("/status/{status}")
	public ResponseEntity<List<Object[]>> status(){
		return ResponseEntity.ok(service.getDepartmentStatus());
		
	}
	@PutMapping("/{id}")
	public ResponseEntity updateStudent(@PathVariable Long id , @RequestBody StudentEntity sten) {
		return ResponseEntity.ok(service.updateStudent(id, sten));
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Long id) {
		service.deleteById(id);
		return ResponseEntity.noContent().build();
		
	}
}
