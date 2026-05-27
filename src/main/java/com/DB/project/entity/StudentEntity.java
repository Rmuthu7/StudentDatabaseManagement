package com.DB.project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="students")
public class StudentEntity {
   
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	@NotBlank(message="Name Is Requried")
	private String fristName;
	
	@NotBlank(message="Name Is Requried")
	private String lastName;
	
	@Email(message="Invalid Email")
	@Column(unique=true)
	private String email;
	
	@NotBlank
	private String department;
	
	@Min(1) @Max(4)
	private int year;
	
	@DecimalMin("0.0") @DecimalMax("10.0")
	private double gpa;
	
	@Enumerated(EnumType.STRING)
	private Status status;
	
	
	 public enum Status {
	        ACTIVE, INACTIVE, GRADUATED
	    }


	 public Long getId() {
		 return Id;
	 }


	 public void setId(Long id) {
		 Id = id;
	 }


	 public String getFristName() {
		 return fristName;
	 }


	 public void setFristName(String fristName) {
		 this.fristName = fristName;
	 }


	 public String getLastName() {
		 return lastName;
	 }


	 public void setLastName(String lastName) {
		 this.lastName = lastName;
	 }


	 public String getEmail() {
		 return email;
	 }


	 public void setEmail(String email) {
		 this.email = email;
	 }


	 public String getDepartment() {
		 return department;
	 }


	 public void setDepartment(String department) {
		 this.department = department;
	 }


	 public int getYear() {
		 return year;
	 }


	 public void setYear(int year) {
		 this.year = year;
	 }


	 public double getGpa() {
		 return gpa;
	 }


	 public void setGpa(double gpa) {
		 this.gpa = gpa;
	 }


	 public Status getStatus() {
		 return status;
	 }


	 public void setStatus(Status status) {
		 this.status = status;
	 }

	 
	
}
