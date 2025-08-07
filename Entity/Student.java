package com.example.Student.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "student")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "student_id")
	private int studentId;
	@NotEmpty(message = "The name is required")
	@Size(min=3,max=100,message="The length  will more than 1 character")
	
	@Column(name = "Name")
	private String name;
	@Column(name = "Email_id")
	private String emailId;
	
	@Column(name  = "PH_NO")
	private Long phNo;
	
	@Column(name = "Gender")
	private String gender;
	
	@Column(name = "Father_name")
	private String fatherName;
	
	@Column(name = "Mother_name")
	private String motherName;

	public Object getPH_NO() {
		// TODO Auto-generated method stub
		return null;
	}
	
}

