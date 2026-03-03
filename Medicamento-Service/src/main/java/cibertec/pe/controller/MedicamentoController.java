package cibertec.pe.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cibertec.pe.model.Medicamento;
import cibertec.pe.service.IMedicamentoService;

@RestController
@RequestMapping("/api/medicamento")
public class MedicamentoController {
	
	@Autowired
	private IMedicamentoService medicamentoService;
	
	@GetMapping("/listAllMedicamentos")
	public List<Medicamento> listarMedicamentos(){
		return medicamentoService.listarMedicamentos();
	}
	
	@GetMapping("/findMedicamento/{id}")
	public Optional<Medicamento> buscarMedicamento(@PathVariable int id){
		return medicamentoService.buscarMedicamento(id);
	}
	
	@PostMapping("/createMedicamento")
	public Medicamento createMedicamento(@RequestBody Medicamento medicamento) {
		return medicamentoService.crearMedicamento(medicamento);
	}
	
	@PutMapping("/editMedicamento/{id}")
	public String editarMedicamento(@PathVariable int id, @RequestBody Medicamento medicamento) {
		return medicamentoService.editarMedicamento(id, medicamento);
	}
	
	@DeleteMapping("/deleteMedicamento/{id}")
	public String eliminarMedicamento(@PathVariable int id) {
		return medicamentoService.eliminarMedicamento(id);
	}
	
	@GetMapping("/listByFichaMedica/{fichaMedicaId}")
	public List<Medicamento> listarPorFicha(@PathVariable Integer fichaMedicaId){
		return medicamentoService.listarMedicamentosPorFichaMedica(fichaMedicaId);
	}

}








