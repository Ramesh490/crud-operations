package com.example.crud.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.crud.dto.UserRequest;
import com.example.crud.entity.User;
import com.example.crud.repository.CrudRepo;

@Service
public class CrudService {

	
	private static final Logger log =
	        LoggerFactory.getLogger(CrudService.class);
	private final CrudRepo crudRepo;
	
	
	public CrudService(CrudRepo crudRepo) {
		super();
		this.crudRepo = crudRepo;
	}


	public List<User> allUsers() {
		log.info("entering the allUsers{} ");
		return crudRepo.findAll();
	}
	
	public User createUser(UserRequest userRequest) {
		
		User user=new User();
		
		user.setName(userRequest.getName());
		user.setDepartment(userRequest.getDepartment());
		user.setCity(userRequest.getCity());
		
		return crudRepo.save(user);
	}

}
