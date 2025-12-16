package com.example.demo.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.entity.CustomArray;
import com.example.demo.repository.CustomArrayRepository;

import customlist.CustomArrayList;

@Component("runner")
public class CustomArrayRunner implements CommandLineRunner{
	@Autowired
	CustomArrayRepository customR;

	CustomArray c=new CustomArray();
	@Override
	public void run(String... args) throws Exception {
		
		
		
		List<CustomArray> obj=customR.findAll();
		
		CustomArrayList<CustomArray> customlist=new CustomArrayList(obj);
		
		for(int i=0;i<customlist.size();i++) {
			CustomArray c=customlist.get(i);
			System.out.println(c);
		}
	     
		
		
	}

}
