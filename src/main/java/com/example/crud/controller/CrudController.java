package com.example.crud.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.crud.dto.UserRequest;
import com.example.crud.entity.User;
import com.example.crud.service.CrudService;
import com.example.crud.service.FileStorageService;

@RestController
@RequestMapping("/users")
public class CrudController {
	
	private final CrudService crudService;
	private final FileStorageService storageService;

	public CrudController(CrudService crudService,FileStorageService storageService) {
		this.crudService = crudService;
		this.storageService = storageService;
	}
	
	@GetMapping(value="/v1",params="version=1")
	public ResponseEntity<List<User>> getUsers(@RequestParam Integer version){
		
		List<User> users = crudService.allUsers();

	    if (users.isEmpty()) {
	        return ResponseEntity.noContent()
	                .header("App-Name", "CRUD Application")
	                .build();
	    }
	    return ResponseEntity.status(HttpStatus.OK).body(users);
	}
	
	@GetMapping(value="/v2",headers = "X-API-VERSION=2")
	public ResponseEntity<List<User>> getUsersV2(){
		
		List<User> users = crudService.allUsers();

	    if (users.isEmpty()) {
	        return ResponseEntity.noContent()
	                .header("App-Name", "CRUD Application")
	                .build();
	    }
	    return ResponseEntity.status(HttpStatus.OK).body(users);
	}
	
	@PostMapping
	public ResponseEntity<User> create(@RequestBody UserRequest userRequest){
		
		//User user=crudService.findByName(name);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(crudService.createUser(userRequest));
	}
	
	@PostMapping(value="/upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> upload(MultipartFile file) throws IOException{
		
		if(file.isEmpty()) {
			return ResponseEntity.badRequest().body("File is empty");
		}
		
		String fileName = storageService.saveCheque(file);
        return ResponseEntity.ok("Uploaded: " + fileName);
		
	}

}
