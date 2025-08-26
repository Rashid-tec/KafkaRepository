package com.delevey.service;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;




@Service
public class KafkaService {
	private static final Logger logger = LoggerFactory.getLogger(KafkaService.class);
	@Autowired
	private KafkaTemplate<String,String>  kafkatemplate;
	public boolean updateLocatin(String location)
	{
		
		this.kafkatemplate.send(AppConstrant.Location_Topic_Name, location);
		logger.info("message Information");
		
		return true;
	}

}
