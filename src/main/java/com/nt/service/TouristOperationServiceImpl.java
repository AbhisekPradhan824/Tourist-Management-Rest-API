package com.nt.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.TouristEntity;
import com.nt.repo.TouristRepository;
import com.nt.vo.TouristVO;

@Service("touristService")
public class TouristOperationServiceImpl implements ITouristOperationService {
	@Autowired
	private TouristRepository repo;
	
	@Override
	public String insertTourist(TouristVO vo) {
		TouristEntity entity=new TouristEntity();
		BeanUtils.copyProperties(vo, entity);
		entity.setCreatedBy(System.getProperty("user.name"));
		
		int id = repo.save(entity).getId();
		
		return "Tourist is registered having Id:: "+id;
	}

	@Override
	public TouristVO fetchTouristbyId(int id) {
		TouristEntity entity=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
		
		TouristVO vo= new TouristVO();
		
		BeanUtils.copyProperties(entity, vo);
		return vo;
	}

	@Override
	public List<TouristVO> fetchAllTourist() {
		List<TouristEntity> list = repo.findAll();
		
		List<TouristVO> vos= new ArrayList<TouristVO>();
		
		list.forEach(tourist->{
			TouristVO vo =new TouristVO();
			BeanUtils.copyProperties(tourist, vo);
			vos.add(vo);
		});
		return vos;
	}

	@Override
	public TouristVO fetchByName(String name) {
		TouristEntity entity = repo.getTouristByName(name.toLowerCase());
		TouristVO vo =new TouristVO();
		BeanUtils.copyProperties(entity, vo);
		return vo;
	}

	@Override
	public String updateTouristDetails(TouristVO vo) {
		Optional<TouristEntity> opt = repo.findById(vo.getId());
		String msg ="Tourist Details Not Found Having Id:: "+vo.getId();
		
		if(opt.isPresent()) {
			TouristEntity entity = opt.get();
			BeanUtils.copyProperties(vo, entity);
			entity.setUpdatedBy(System.getProperty("user.name"));
			repo.save(entity);
			msg=vo.getId()+ " Tourist Details Updated Successfully..";
		}
		return msg;
	}

	@Override
	public String updateTouristBudget(int id, double percentage) {
		Optional<TouristEntity> opt=repo.findById(id);
		String msg=id+" id Tourist not found ";
		if(opt.isPresent()) {
			TouristEntity ent = opt.get();
			double budget = ent.getBudget()+(ent.getBudget()*(percentage/100));
			ent.setBudget(budget);
			repo.save(ent);
			msg=id +" Tourist Budget is updated new Budget is :: "+budget;
		}
		return msg;
	}
	
	
	@Override
	public String deleteTouristbyId(int id) {
		Optional<TouristEntity> opt = repo.findById(id);
		String msg = "No Records found for deletion";
		if(opt.isPresent()) {
			repo.deleteById(id);
			msg = "Tourist Record Deleted Successfully...";
		}
		return msg;
	}

	@Override
	public String deleteTouristDatabyRange(double start, double end) {
		int count = repo.deleteTouristInRange(start, end);
		
		return count==0?"Tourist not found for deletion": count+ " no of tourists found and deleted";
	}


}
