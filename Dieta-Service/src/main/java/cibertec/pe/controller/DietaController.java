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

import cibertec.pe.model.Dieta;
import cibertec.pe.service.IDietaService;

@RestController
@RequestMapping("/api/dieta")
public class DietaController {
	
	@Autowired
	private IDietaService dietaService;
	
	@GetMapping("/listAllDietas")
	public List<Dieta> listarDietas(){
		return dietaService.listarDieta();
	}
	
	@GetMapping("/findDieta/{id}")
	public Optional<Dieta> buscarDieta(@PathVariable int id){
		return dietaService.buscarDieta(id);
	}
	
	@PostMapping("/createDieta")
	public Dieta crearDieta(@RequestBody Dieta dieta){
		return dietaService.crearDieta(dieta);
	}
	
	@PutMapping("/editDieta/{id}")
	public String editarDieta(@PathVariable int id, @RequestBody Dieta dieta) {
		return dietaService.editarDieta(id, dieta);
	}
	
	@DeleteMapping("/deleteDieta/{id}")
	public String eliminarDieta(@PathVariable int id) {
	    return dietaService.eliminarDieta(id);
	}
	
	@GetMapping("/listByAnimal/{animalId}")
	public List<Dieta> listarPorAnimal(@PathVariable Integer animalId){
		return dietaService.listarDietaPorAnimal(animalId);
	}
	

}







