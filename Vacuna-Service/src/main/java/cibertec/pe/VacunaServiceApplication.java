package cibertec.pe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.ConfigurableApplicationContext;

import cibertec.pe.service.VacunaImplement;
import jakarta.xml.ws.Endpoint;

@SpringBootApplication
@EnableDiscoveryClient
public class VacunaServiceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = 
		SpringApplication.run(VacunaServiceApplication.class, args);
		VacunaImplement service = context.getBean(VacunaImplement.class);
		
		Endpoint.publish("http://0.0.0.0:8084/ws/vcn", service);
		
		System.out.println("Vacuna Service is running...");
	}

}
