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

import cibertec.pe.model.Evolucion;
import cibertec.pe.service.IEvolucionService;

@RestController
@RequestMapping("/api/fauna/evolucion")
public class EvolucionController {
	
	@Autowired
	private IEvolucionService evoService;
	
	@GetMapping("/listAllEvoluciones")
	public List<Evolucion> listarEvoluciones(){
		return evoService.listarEvoluciones();
	}
	
	@GetMapping("/findEvolucion/{id}")
	public Optional<Evolucion> buscarEvolucion(@PathVariable int id) {
		return evoService.buscarEvolucion(id);
	}
	
	@PostMapping("/createEvolucion")
	public Evolucion crearEvolucion(@RequestBody Evolucion evolucion) {
		return evoService.crearEvolucion(evolucion);
	}
	
	@PutMapping("/editEvolucion/{id}")
	public String editarEvolucion(@PathVariable int id, @RequestBody Evolucion evolucion) {
		return evoService.editarEvolucion(id, evolucion);
	}
	
	@DeleteMapping("/deleteEvolucion/{id}")
	public String eliminarEvolucion(@PathVariable int id) {
		return evoService.eliminarEvolucion(id);
	}
	
	@GetMapping("/listEvolucionesByAnimal/{idAnimal}")
	public List<Evolucion> listarEvolucionesPorAnimal(@PathVariable int idAnimal){
		return evoService.listarEvolucionesPorAnimal(idAnimal);
	}
	

}








