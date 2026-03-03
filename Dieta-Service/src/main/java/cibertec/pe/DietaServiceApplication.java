package cibertec.pe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.ConfigurableApplicationContext;

import cibertec.pe.service.DietaImplement;
import jakarta.xml.ws.Endpoint;

@SpringBootApplication
@EnableDiscoveryClient
public class DietaServiceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = 
		SpringApplication.run(DietaServiceApplication.class, args);
		DietaImplement serviceDta = context.getBean(DietaImplement.class);
		
		Endpoint.publish("http://0.0.0.0:8090/ws/dta", serviceDta);
		
		System.out.println("Dieta Service is running...");
	}

}
