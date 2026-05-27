package com.DB.project.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.DB.project.entity.StudentEntity;

@Service
public interface StudentService {
     
	StudentEntity createStudent(StudentEntity sten);
	
	List<StudentEntity> getAllStudents();
	
	StudentEntity getById(Long id);
	
	List<StudentEntity> getByDepartment(String department);
	
	List<StudentEntity> search(String keyword);
	
	List<Object[]> getDepartmentStatus();

	StudentEntity updateStudent(Long id, StudentEntity update);
	
	 void  deleteById(Long id);

	
	
	
}
