package cibertec.pe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.ConfigurableApplicationContext;

import cibertec.pe.service.EmpleadoImplement;
import jakarta.xml.ws.Endpoint;

@SpringBootApplication
@EnableDiscoveryClient
public class EmpleadoServiceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = 
		SpringApplication.run(EmpleadoServiceApplication.class, args);
		EmpleadoImplement service = context.getBean(EmpleadoImplement.class);
		
		Endpoint.publish("http://0.0.0.0:8091/ws/emp", service);
		
		System.out.println("Empleado Service - INICIALIZADO");
	}

}
