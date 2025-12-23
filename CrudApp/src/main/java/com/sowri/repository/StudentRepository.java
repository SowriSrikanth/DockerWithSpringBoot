package com.sowri.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.sowri.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{
	
	//By using nativeQuery=true you can use SQL queries otherwise you must use JPQL
	@Query(nativeQuery = true,value="SELECT * FROM Student ORDER BY year")
	List<Student> ascendingOrder();
	
	

}
