package cibertec.pe.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import cibertec.pe.entity.Empleado;

@FeignClient( name = "Empleado-Service", url = "http://empleado-service:9009")
public interface EmpleadoFeignClient {
	
	@GetMapping("/api/empleado/findEmpleado/{id}")
	Empleado obtenerEmpleado(@PathVariable int id);	
	
}
