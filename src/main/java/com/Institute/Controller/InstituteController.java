package com.Institute.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Insititute.Org.InstituteEntity;
import com.Institute.Service.InstituteService;

@RestController
@RequestMapping(value = "/Institute/api")

public class InstituteController {

	@Autowired
	InstituteService is;

	//saveAll()
	@PostMapping(value = "/SaveValues")
	public String postObj(@RequestBody List<InstituteEntity> i) {
		return is.postObj(i);
	}
	
	//findAll()->getting values
	@GetMapping(value="/getValues")
	public List<InstituteEntity>getValue() {
		return is.getValue();
	}
	
	
	@GetMapping(value="/getMax")
	public int getMax() {
		return is.getMax();
	}
	
	@GetMapping(value="/getMaxObj")
	public InstituteEntity getMaxObj(){
		return is.getMaxObj();
	}
	
	@GetMapping(value="/locationCount")
	public Long count() {
		return is.count();
	}

	@GetMapping(value="/getMaxFees")
	public Integer getMax1() {
		return is.getMax1();
	}
	
	@GetMapping(value="/getFees/{a}")
	public List<InstituteEntity>getFees(@PathVariable Integer a){
		return is.getFees(a);
	}
	
    @GetMapping(value="/getMinFees")
     public Integer getMin() {
    	return is.getMin();
    }
    
    @GetMapping(value="/getFeesObj/{b}")
    public List<InstituteEntity>getfeesObj(@PathVariable Integer b){
    	return is.getfeesObj(b);
    }
    
    @GetMapping(value="/firstLetter")
      public List<InstituteEntity>firstLetter() {
    	return is.firstLetter();
      }
    
    @GetMapping(value="/average")
    public Integer getAvg() {
    	return is.getAvg();
    }
    
    @GetMapping(value="/between")
    public List<InstituteEntity>between(){
    	return is.between();
    }
    
    @GetMapping(value="/getLetter")
    public List<InstituteEntity>getLetter(@PathVariable String a){
    	return is.getLetter(a);
    }
    
    @GetMapping(value="/sum")
    public Integer sum(){
    	return is.sum();
    }
    
   // values from Entity class:
    @GetMapping(value="/getMax2")
    public List<InstituteEntity>getMax2(){
    return is.getMax2();
    }
     @GetMapping(value="/getValues1")
     public String getValues1(){
     return is.getValues1();
     }}
    
 
	
	
