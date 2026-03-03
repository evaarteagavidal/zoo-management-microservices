package cibertec.pe.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import cibertec.pe.entity.Medicamento;

@FeignClient(name = "Medicamento-Service", url = "http://medicamento-service:9003")
public interface MedicamentoFeignClient {

    @GetMapping("/api/medicamento/listByFichaMedica/{fichaMedicaId}")
    List<Medicamento> listarPorFicha(@PathVariable Integer fichaMedicaId);
    
    @PostMapping("/api/medicamento/createMedicamento")
    Medicamento registrarMedicamento(@RequestBody Medicamento medicamento);
}