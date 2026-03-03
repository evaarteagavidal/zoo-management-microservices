package cibertec.pe.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import cibertec.pe.entity.Dieta;


@FeignClient(name = "Dieta-Service", url = "http://dieta-service:9007")
public interface DietaFeignClient {
	
	@GetMapping("/api/dieta/listByAnimal/{animalId}")
    List<Dieta> listarPorAnimal(@PathVariable Integer animalId);
	
	@PostMapping("/api/dieta/createDieta")
	Dieta registrarDieta(@RequestBody Dieta dieta);
	
}
