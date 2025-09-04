package com.Institute.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.Insititute.Org.InstituteEntity;
import com.Institute.Repository.InstituteRepository;

@Repository
public class InstituteDao {	
	@Autowired
	InstituteRepository ir;
	
	public String postObj(@RequestBody List<InstituteEntity>i) {
		ir.saveAll(i);
		return "Saved Successfully";
	}
	
	public List<InstituteEntity>getValue(){
		return ir.findAll(); 
	}
	
	public Integer getMax1() {
		return ir.getMax1();
	}
	
	public List<InstituteEntity>getFees(Integer a){
		return ir.getFees(a);
	}
	
	public Integer getMin() {
		return ir.getMin();
	}
	
	public List<InstituteEntity>getfeesObj(Integer b){
		return ir.getfeesObj(b);
	}
	
	public List<InstituteEntity>firstLetter() {
		return ir.firstLetter();
	}
	
	public Integer getAvg() {
		return ir.getAvg();	
	}
	
	public List<InstituteEntity>between(){
		return ir.between();
	}
	public List<InstituteEntity>getLetter(@PathVariable String a){
		return ir.getLetter(a);
	}
	
	public Integer sum() {
		return ir.sum();
	}
	
	// values from Entity class
	public List<InstituteEntity>getMax2(){
		return ir.getMax2();
	}
	
	public String getValues1(){
	 return ir.getValues1();
	 
}
	}
