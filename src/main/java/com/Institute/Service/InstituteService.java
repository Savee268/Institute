package com.Institute.Service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.Insititute.Org.InstituteEntity;
import com.Institute.Dao.InstituteDao;

@Service
public class InstituteService {
	
	@Autowired
	InstituteDao id;
	
	//saveAll()
	public String postObj(@RequestBody List<InstituteEntity>i) {
		return id.postObj(i);
	}
	
	//findAll()
	public List<InstituteEntity>getValue() {
		return id.getValue();
		}
	
	public int getMax() {
		List<InstituteEntity>x=id.getValue();
		 return x.stream().map(y->y.getFees()).max(Comparable::compareTo).get();
	}

	public InstituteEntity getMaxObj() {
	List<InstituteEntity>x=id.getValue();
	  return x.stream().max(Comparator.comparing(InstituteEntity::getFees)).get();
}
	
	public Long count() {
	List<InstituteEntity>x=id.getValue();
	 return x.stream().map(y->y.getLocation()).count();
	}
	
	public Integer getMax1() {
		return id.getMax1();
	}
	
	public List<InstituteEntity>getFees(Integer a){
		return id.getFees(a);
	}
	
	public Integer getMin(){
		return id.getMin();
	}
	
	public List<InstituteEntity>getfeesObj(Integer b) {
		return id.getfeesObj(b);
	}
   
	public List<InstituteEntity>firstLetter(){
		return id.firstLetter();
	}
	
	public Integer getAvg() {
		return id.getAvg();
	}
	
	public List<InstituteEntity>between(){
		return id.between();
	}
	public List<InstituteEntity>getLetter(@PathVariable String a){
		return id.getLetter(a);
	}
	
	public Integer sum() {
		return id.sum();
	}

// values from Entity class:
   public List<InstituteEntity>getMax2(){
	   return id.getMax2();
   }
   public String getValues1(){
    return id.getValues1();
    }
    
   }