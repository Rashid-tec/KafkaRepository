package com.delevey.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.delevey.service.KafkaService;

import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping("/update")
public class KafkController {
	
	
	@Autowired
	private KafkaService kafkaservice;
	@PostMapping("/location")
	public ResponseEntity<?> postMethodName(String entity) {
		
		for(int i=0;i<200000;i++)
		{
			this.kafkaservice.updateLocatin("("+Math.round(Math.random()*100)+" , " +Math.round(Math.random()*100)	+")");
		}
		
	return new ResponseEntity<>(Map.of("Meaasge","Location Updated"),HttpStatus.OK);
	}
	

}
