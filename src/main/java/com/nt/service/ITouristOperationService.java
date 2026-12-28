package com.nt.service;

import java.util.List;

import com.nt.vo.TouristVO;

public interface ITouristOperationService {
	
	public String insertTourist(TouristVO vo);
	
	public TouristVO fetchTouristbyId(int id);
	
	public List<TouristVO> fetchAllTourist();
	
	public TouristVO fetchByName(String name);
	
	public String updateTouristDetails(TouristVO vo);
	
	public String updateTouristBudget(int id, double percentage);
	
	public String deleteTouristbyId(int id);

	public String deleteTouristDatabyRange(double start, double end);
	
	
}
