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

import cibertec.pe.model.Recinto;
import cibertec.pe.service.IRecintoService;

@RestController
@RequestMapping("/api/recinto")
public class RecintoController {
	
	@Autowired
	private IRecintoService recintoService;
	
	@GetMapping("/listAllRecintos")
	public List<Recinto> listarRecintos(){
		return recintoService.listRecintos();
	}
	
	@GetMapping("/findRecinto/{id}")
	public Optional<Recinto> buscarRecinto(@PathVariable int id){
		return recintoService.findRecinto(id);
	}
	
	@PostMapping("/createRecinto")
	public Recinto crearRecinto(@RequestBody Recinto recinto) {
		return recintoService.crearRecinto(recinto);
	}
	
	@PutMapping("/editRecinto/{id}")
	public String editarRecinto(@PathVariable int id, @RequestBody Recinto recinto) {
		return recintoService.editarRecinto(id, recinto);
	}
	
	@DeleteMapping("/deleteRecinto/{id}")
	public String eliminarRecinto(@PathVariable int id) {
		return recintoService.eliminarRecinto(id);
	}
	
	@GetMapping("/listByAnimal/{animalId}")
	public List<Recinto> listarPorAnimal(@PathVariable Integer animalId){
		return recintoService.listarRecintoPorAnimal(animalId);
	}
	

}












