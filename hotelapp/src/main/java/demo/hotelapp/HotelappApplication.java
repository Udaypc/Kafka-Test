package demo.hotelapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;
import demo.hotelapp.constant.KafkaConstant;

@SpringBootApplication
public class HotelappApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotelappApplication.class, args);
	}
	
	@KafkaListener(topics= KafkaConstant.TOPIC,groupId="my_group_order")
	public void getOrder(String order) {
		System.out.println(order);
	}
}
