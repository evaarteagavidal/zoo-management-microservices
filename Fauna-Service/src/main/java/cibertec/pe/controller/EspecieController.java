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

import cibertec.pe.model.Especie;
import cibertec.pe.service.IEspecieService;

@RestController
@RequestMapping("/api/fauna/especie")
public class EspecieController {
	
	@Autowired
	private IEspecieService especieService;
	
	@GetMapping("/listAllEspecies")
	public List<Especie> listarEspecies(){
		return especieService.listarEspecies();
	}
	
	@GetMapping("/findEspecies/{id}")
	public  Optional<Especie> buscarEspecie(@PathVariable int id) {
		return especieService.buscarEspecie(id);
	}
	
	@PostMapping("/createEspecies")
	public Especie crearEspecie(@RequestBody Especie especie) {
		return especieService.crearEspecie(especie);
	}
	
	@PutMapping("/editEspecies/{id}")
	public String editarEspecie(@PathVariable int id ,@RequestBody Especie especie) {
		return especieService.editarEspecie(id, especie);
	}
	
	@DeleteMapping("/deleteEspecies/{id}")
	public String eliminarEspecie(@PathVariable int id) {
		return especieService.eliminarEspecie(id);
	}

}














