package cibertec.pe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.ConfigurableApplicationContext;

import cibertec.pe.service.FichaMedicaImplement;
import jakarta.xml.ws.Endpoint;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class FichaMedicaServiceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = 
		SpringApplication.run(FichaMedicaServiceApplication.class, args);
		FichaMedicaImplement service = context.getBean(FichaMedicaImplement.class);
		
		Endpoint.publish("http://0.0.0.0:8088/ws/fms", service);
		
		System.out.println("Ficha Medica Service is running...");
	}

}
