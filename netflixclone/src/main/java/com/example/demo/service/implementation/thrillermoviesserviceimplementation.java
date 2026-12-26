package com.example.demo.service.implementation;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.models.thrillermovies;
import com.example.demo.repository.thrillermoviesrepository;
import com.example.demo.service.thrillermoviesservice;
@Service
public class thrillermoviesserviceimplementation implements thrillermoviesservice {
	final thrillermoviesrepository repo;

	thrillermoviesserviceimplementation(thrillermoviesrepository repo) {
		this.repo = repo;
	}
	@Override
	public List<thrillermovies> gettmservicedata() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
