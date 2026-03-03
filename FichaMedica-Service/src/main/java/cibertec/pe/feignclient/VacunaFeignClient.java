package cibertec.pe.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import cibertec.pe.entity.Vacuna;

@FeignClient(name = "Vacuna-Service", url = "http://vacuna-service:9002")
public interface VacunaFeignClient {

    @GetMapping("/api/vacuna/listByFichaMedica/{fichaMedicaId}")
    List<Vacuna> listarPorFicha(@PathVariable Integer fichaMedicaId);
    
    @PostMapping("/api/vacuna/createVacuna")
    Vacuna registrarVacuna(@RequestBody Vacuna vacuna);
}

