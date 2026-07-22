package com.example.tiny.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tiny.dto.TinyUrlRequest;
import com.example.tiny.dto.TinyUrlResponse;
import com.example.tiny.service.TinyUrlService;

@RestController
@RequestMapping("/tiny")
public class TinyUrlController {

	private final TinyUrlService tinyUrlService;

	public TinyUrlController(TinyUrlService tinyUrlService) {
		super();
		this.tinyUrlService = tinyUrlService;
	}
	    @PostMapping
	    public ResponseEntity<TinyUrlResponse> createShortUrl(
	            @RequestBody TinyUrlRequest request) {

	        String shortCode =
	        		tinyUrlService.generateShortUrl(request.getLongUrl());

	        return ResponseEntity.ok(
	                new TinyUrlResponse(
	                        "http://localhost:8080/api/" + shortCode));
	    }
	    @GetMapping("/{shortCode}")
	    public ResponseEntity<Void> redirect(
	            @PathVariable String shortCode) {

	        String longUrl = tinyUrlService.getLongUrl(shortCode);

	        HttpHeaders headers = new HttpHeaders();
	        headers.add("Location", longUrl);

	        return new ResponseEntity<>(headers,
	                HttpStatus.FOUND);   //302 Redirect
	    }
	
}
