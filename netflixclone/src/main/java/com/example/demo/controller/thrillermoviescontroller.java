package com.example.demo.controller;


import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.models.thrillermovies;
import com.example.demo.service.thrillermoviesservice;
@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class thrillermoviescontroller {
	final thrillermoviesservice service;

	thrillermoviescontroller(thrillermoviesservice service) {
		this.service = service;
	}
	@GetMapping("/thrillermoviesdata")
	public List<thrillermovies> gettmservicedata(){
		return service.gettmservicedata();	
		}
}
