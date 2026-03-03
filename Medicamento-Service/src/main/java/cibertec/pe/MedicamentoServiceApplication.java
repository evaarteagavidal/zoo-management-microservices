package cibertec.pe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.ConfigurableApplicationContext;

import cibertec.pe.service.MedicamentoImplement;
import jakarta.xml.ws.Endpoint;

@SpringBootApplication
@EnableDiscoveryClient
public class MedicamentoServiceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = 
		SpringApplication.run(MedicamentoServiceApplication.class, args);
		MedicamentoImplement serviceMed = context.getBean(MedicamentoImplement.class);
		
		Endpoint.publish("http://0.0.0.0:8089/ws/med", serviceMed);
		
		System.out.println("Medicamento Service is running...");
	}

}
