package com.nt.vo;

import java.time.LocalDateTime;

import lombok.Data;
@Data
public class TouristVO {
	private Integer id;
	private String name;
	private String city;
	private String packageType;
	private Double budget;
	private LocalDateTime dob;
}
