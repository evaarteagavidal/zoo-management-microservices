package cibertec.pe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.ConfigurableApplicationContext;

import cibertec.pe.service.RecintoImplement;
import jakarta.xml.ws.Endpoint;

@SpringBootApplication
@EnableDiscoveryClient
public class RecintoServiceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = 
		SpringApplication.run(RecintoServiceApplication.class, args);
		RecintoImplement service = context.getBean(RecintoImplement.class);
		
		Endpoint.publish("http://0.0.0.0:8092/ws/rcn", service);
		
		System.out.println("Recinto Service is running...");
	}

}
