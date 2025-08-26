package com.delevey;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import com.delevey.service.AppConstrant;

@Configuration
public class ConfigurationKafkaTopic {
	
	@Bean
	public NewTopic topic()
	{
		return TopicBuilder
				.name(AppConstrant.Location_Topic_Name)
				.partitions(1)
				.replicas(1)
				.build();
	}

}
