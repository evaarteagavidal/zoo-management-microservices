package cibertec.pe.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import cibertec.pe.entity.Animal;
import cibertec.pe.entity.AnimalDetalle;

@FeignClient(name = "Fauna-Service", url = "http://fauna-service:9004")
public interface FaunaFeignClient {
	
	@GetMapping("/api/fauna/animal/findAnimal/{id}")
	Animal obtenerAnimal(@PathVariable Integer id);
	
	@GetMapping("/api/fauna/animal/detalle/{id}")
    AnimalDetalle obtenerDetalle(@PathVariable Integer id);
	
}
