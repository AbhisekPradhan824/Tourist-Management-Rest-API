package com.nt.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name="REST_TOURIST")
public class TouristEntity {
	//Basic Attributes
	@Id
	@SequenceGenerator(name="seq1", sequenceName="TOURIST_ID_SEQ", initialValue=1001, allocationSize = 1)
	@GeneratedValue(generator="seq1", strategy = GenerationType.SEQUENCE)
	private Integer id;
	@NonNull
	@Column(length=30)
	private String name;
	
	@NonNull
	@Column(length = 30)
	private String city;
	
	@NonNull
	@Column(length=30)
	private String packageType;
	
	@NonNull
	private Double budget;
	
	@NonNull
	private LocalDateTime dob;
	
	
	
	//Meta Attributes
	
	@Column(length=30,updatable=false)
	private String createdBy;
	@Column(length=30,insertable=false)
	private String updatedBy;
	
	@CreationTimestamp
	@Column(updatable=false)
	private LocalDateTime createdDate;
	
	@UpdateTimestamp
	private LocalDateTime updatedDate;
	
	@Version
	private Integer updateCount;

}
