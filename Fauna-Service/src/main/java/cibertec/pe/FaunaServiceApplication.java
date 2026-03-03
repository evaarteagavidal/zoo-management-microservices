package cibertec.pe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.ConfigurableApplicationContext;

import cibertec.pe.service.AnimalImplement;
import cibertec.pe.service.EspecieImplement;
import cibertec.pe.service.EvolucionImplement;
import jakarta.xml.ws.Endpoint;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class FaunaServiceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = 
		SpringApplication.run(FaunaServiceApplication.class, args);
		EspecieImplement serviceEsp = context.getBean(EspecieImplement.class);
		EvolucionImplement serviceEvo = context.getBean(EvolucionImplement.class);
		AnimalImplement serviceAnm = context.getBean(AnimalImplement.class);
		
		Endpoint.publish("http://0.0.0.0:8085/ws/esp", serviceEsp);
	    Endpoint.publish("http://0.0.0.0:8086/ws/evo", serviceEvo);
	    Endpoint.publish("http://0.0.0.0:8087/ws/anm", serviceAnm);
		
		System.out.println("Fauna Service is running...");
	}

}
