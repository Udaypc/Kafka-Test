package demo.hotelapp.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import demo.hotelapp.constant.KafkaConstant;

import demo.hotelapp.entity.Order;

@Configuration
public class KafkaConsumerConfig {

	@Bean
	ConsumerFactory<String, Order> consumerFactory(){
		Map<String, Object> kafkaProps =new HashMap<>();
		kafkaProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, KafkaConstant.KAFKA_HOST);
		kafkaProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
		kafkaProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
		
		return new DefaultKafkaConsumerFactory<>(kafkaProps, new StringDeserializer(), new JsonDeserializer<>());
	}
	
	@Bean
	ConcurrentKafkaListenerContainerFactory<String, Order> getFactoryListener(){
		ConcurrentKafkaListenerContainerFactory<String, Order> kafkaListener=new ConcurrentKafkaListenerContainerFactory<>();
		kafkaListener.setConsumerFactory(consumerFactory());
		return kafkaListener;
	}
}
