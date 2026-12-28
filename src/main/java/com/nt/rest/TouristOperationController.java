package com.nt.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.service.ITouristOperationService;
import com.nt.vo.TouristVO;

@RestController
@RequestMapping("/tourist-api")
public class TouristOperationController {

	@Autowired
	private ITouristOperationService service;

	@PostMapping("/register")
	public ResponseEntity<String> enrollTourist(@RequestBody TouristVO vo) {

		String msg = service.insertTourist(vo);

		ResponseEntity<String> res = new ResponseEntity<String>(msg, HttpStatus.CREATED);
		return res;

	}

	@GetMapping("/find/{id}")
	public ResponseEntity<TouristVO> displayDetailsById(@PathVariable int id) {
			TouristVO vo = service.fetchTouristbyId(id);
			return new ResponseEntity<TouristVO>(vo, HttpStatus.OK);
	}

	@GetMapping("/findAll")
	public ResponseEntity<List<TouristVO>> displayAllTourist() {

		List<TouristVO> vos = service.fetchAllTourist();

		return new ResponseEntity<List<TouristVO>>(vos, HttpStatus.OK);

	}

	@GetMapping("/find/name/{name}")
	public ResponseEntity<TouristVO> displayTouristByName(@PathVariable String name) {

		TouristVO vo = service.fetchByName(name);
		return new ResponseEntity<TouristVO>(vo, HttpStatus.OK);

	}

	@PutMapping("/modify")
	public ResponseEntity<String> modifyTouristData(@RequestBody TouristVO vo) {
		try {
			String msg = service.updateTouristDetails(vo);

			return new ResponseEntity<String>(msg, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>("Internal problem while Updating Data..", HttpStatus.NOT_MODIFIED);
		}
	}

	@PatchMapping("/update/budget/{id}/{percent}")
	public ResponseEntity<String> modifyTouristBudget(@PathVariable int id, @PathVariable double percent) {

		String msg = service.updateTouristBudget(id, percent);
		return new ResponseEntity<String>(msg, HttpStatus.OK);

	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> removeTouristById(@PathVariable int id) {

		String msg = service.deleteTouristbyId(id);
		return new ResponseEntity<String>(msg, HttpStatus.OK);

	}

	@DeleteMapping("/delete/range/{start}/{end}")
	public ResponseEntity<String> removeTouristbyBudgetRange(@PathVariable int start, @PathVariable int end) {

		String msg = service.deleteTouristDatabyRange(start, end);
		return new ResponseEntity<String>(msg, HttpStatus.OK);

	}

}
