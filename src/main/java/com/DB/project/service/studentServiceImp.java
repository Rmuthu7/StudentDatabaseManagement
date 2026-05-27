package com.DB.project.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.DB.project.Exception.ResourceNotFoundException;
import com.DB.project.Repository.StudentRepository;
import com.DB.project.entity.StudentEntity;

@Service
public class StudentServiceImp implements StudentService {
        
	 private final  StudentRepository repository;
	 
	 @Autowired
	 public StudentServiceImp(StudentRepository repository) {
		 this.repository=repository;
	 }

	 @Override
	 public StudentEntity createStudent(StudentEntity sten) {
		return repository.save(sten);
	 }

	 @Override
	 public List<StudentEntity> getAllStudents() {
		
		return repository.findAll();
	 }

	 @Override
	 public StudentEntity getById(Long id) {
		
		return repository.findById(id).orElseThrow(()->new  ResourceNotFoundException("Student Id Not Found"+id));
	 }

	 @Override
	 public List<StudentEntity> getByDepartment(String department) {
		
		return repository.findByDepartment(department);
	 }

	 @Override
	 public List<StudentEntity> search(String keyword) {
		return repository.findByKeyWord(keyword);
	 }

	 @Override
	 public List<Object[]> getDepartmentStatus() {
		
		return repository.getDepartmentStats();
	 }
	

	 @Override
	 public StudentEntity updateStudent(Long id, StudentEntity update) {
		 StudentEntity exist=getById(id);
		 exist.setFristName(update.getFristName());
		 exist.setLastName(update.getLastName());
		 exist.setDepartment(update.getDepartment());
		 exist.setEmail(update.getEmail());
		 exist.setGpa(update.getGpa());
		 exist.setYear(update.getYear());
		 exist.setStatus(update.getStatus());
		 
		return repository.save(exist);
	 }

	 @Override
	 public void deleteById(Long id) {
		
		repository.deleteById(id);
	 }

	 
	


	




}
