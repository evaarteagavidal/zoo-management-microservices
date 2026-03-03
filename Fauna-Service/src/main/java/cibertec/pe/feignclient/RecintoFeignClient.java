package cibertec.pe.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import cibertec.pe.entity.Recinto;


@FeignClient(name = "Recinto-Service", url = "http://recinto-service:9005")
public interface RecintoFeignClient {
	
	@GetMapping("/api/recinto/listByAnimal/{animalId}")
    List<Recinto> listarPorAnimal(@PathVariable Integer animalId);
	
	@PostMapping("/api/recinto/createRecinto")
	Recinto registrarRecinto(@RequestBody Recinto recinto);
	
}
