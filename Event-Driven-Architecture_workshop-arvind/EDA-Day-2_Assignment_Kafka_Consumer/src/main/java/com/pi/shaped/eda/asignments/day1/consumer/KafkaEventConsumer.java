package com.pi.shaped.eda.asignments.day1.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaEventConsumer {
	
	@KafkaListener(topics = "order_placed_topic")
	public void recievedMessage(String message) {
		System.out.println("Message Received is : "+ message);
	}

}
