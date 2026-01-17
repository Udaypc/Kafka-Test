package demo.customerapp.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import demo.customerapp.constant.kafkaConstant;
import demo.customerapp.entity.Order;

@Configuration
public class KafkaProducerConfig {
	
	@Bean
	ProducerFactory<String, Order> producerFactory(){
		Map<String,Object> kafkaProps=new HashMap<>();
		kafkaProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG,kafkaConstant.KAFKA_HOST );
		kafkaProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
		kafkaProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
		return new DefaultKafkaProducerFactory<>(kafkaProps);
		
	}
	
	@Bean
	KafkaTemplate<String, Order> getKafkaTemplate(){
		return new KafkaTemplate<>(producerFactory());
	}

}
