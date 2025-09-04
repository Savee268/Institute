package com.Institute.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Insititute.Org.InstituteEntity;

public interface InstituteRepository extends JpaRepository<InstituteEntity,Integer> {

	@Query(value="select max(fees)FROM institutetable ",nativeQuery=true)
	public Integer getMax1();

	@Query(value="SELECT * FROM institutetable WHERE fees=?",nativeQuery=true)
	public List<InstituteEntity>getFees(Integer a);
	
	@Query(value="select min(fees)FROM institutetable",nativeQuery=true)
	public Integer getMin();
	
	@Query(value="select * FROM institutetable WHERE fees>?",nativeQuery=true)
	public List<InstituteEntity>getfeesObj(Integer b); 
	
	@Query(value="select* FROM institutetable WHERE name Like 'g%'",nativeQuery=true)
	public List<InstituteEntity>firstLetter();
	
	@Query(value="select avg(fees)FROM institutetable",nativeQuery=true)
	public Integer getAvg();
	
	@Query(value="select*FROM institutetable WHERE location Like '%a%'",nativeQuery=true)
	public List<InstituteEntity>between();
	
	@Query(value="select*FROM institutetable WHERE name Like '%?%'",nativeQuery=true)
	public List<InstituteEntity>getLetter(String a);
	
	@Query(value="select sum(fees)From institutetable",nativeQuery=true)
	public Integer sum();
	
	// values from Entity class:
	//print the object details of fees equals the given value:
	@Query(value="select e FROM InstituteEntity e WHERE e.fees=60000")
	 public List<InstituteEntity>getMax2();
	 
	//print the name if fees equals the given value:
	@Query(value="select e.name FROM  InstituteEntity e WHERE e.fees=60000")
	  public String getValues1();
	 
}