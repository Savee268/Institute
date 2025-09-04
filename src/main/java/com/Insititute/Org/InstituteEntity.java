package com.Insititute.Org;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity        //Stores object in database
@Table(name="institutetable")

public class InstituteEntity {
	
	@Id         // it will the provide the id by default & one by one
	@GeneratedValue(strategy=GenerationType.IDENTITY)  
    
	private int instituteId;
	private String name;
	private String location;
	private int noOfStudents;
	private int fees;
	

  
    public int getInstituteId() {
    	return instituteId;
    }
    public void setInstituteId(int instituteId) {
    	this.instituteId=instituteId;
    }
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public  String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	} 
	public int getNoOfStudents() {
		return noOfStudents;
	}
	public void setNoOfStudents(int noOfStudents) {
		this.noOfStudents = noOfStudents;
	}
	 public int getFees() {
	 return fees;
	 }
     public void setFees(int fees) {
     this.fees = fees;
		}
	}
