 package com.edutrack.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Students {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
	private String name;
	private String department;
	private String batch;
	private double cgpa;	
    @Column(unique = true)
	private String rollnumber;
	private String address;
	private String dateofbirth;

	

}
