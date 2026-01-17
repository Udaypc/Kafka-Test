package demo.customerapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import demo.customerapp.entity.Order;
import demo.customerapp.service.CustomerService;

@RestController
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;

	@PostMapping("/addOrder")
	public void addOrder(@RequestBody Order order) {
		customerService.createOrder(order);
	}
	
	
}
