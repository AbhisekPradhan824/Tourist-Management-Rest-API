package com.nt.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.nt.entity.TouristEntity;


public interface TouristRepository extends JpaRepository<TouristEntity, Integer> {
	@Query("FROM TouristEntity WHERE lower(name)=:name")
	public TouristEntity getTouristByName(String name);
	
	@Query("DELETE FROM TouristEntity WHERE budget BETWEEN :start AND :end")
	@Transactional
	@Modifying
	public int deleteTouristInRange(double start, double end);

}
