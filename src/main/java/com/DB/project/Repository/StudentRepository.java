package com.DB.project.Repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.DB.project.entity.StudentEntity;

import jakarta.transaction.Status;

public interface StudentRepository extends JpaRepository<StudentEntity ,Long>{
       
	List<StudentEntity> findByDepartment(String department);
	
	List<StudentEntity> findByYearAndStatus(int year , Status status);
	
	List<StudentEntity> findByGpaGreaterThanEqual(double minGpa);
	
	 @Query("SELECT s FROM StudentEntity s WHERE " +               
	           "LOWER(s.fristName) LIKE LOWER(CONCAT('%', :kw, '%')) OR " +
	           "LOWER(s.email) LIKE LOWER(CONCAT('%', :kw, '%'))")
	List<StudentEntity> findByKeyWord(@Param("keyword") String keyword);
	
	
	 @Query("SELECT s.department, COUNT(s), AVG(s.gpa) FROM StudentEntity s GROUP BY s.department")
	List<Object[]> getDepartmentStats();

}
