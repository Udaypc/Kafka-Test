package demo.customerapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import demo.customerapp.constant.kafkaConstant;
import demo.customerapp.entity.Order;

@Service
public class CustomerService {
	
	@Autowired
	private KafkaTemplate<String, Order> kafkaTemplate;
	
	public void createOrder(Order order) {
		kafkaTemplate.send(kafkaConstant.TOPIC, order.getId(), order);
	}
	
}
