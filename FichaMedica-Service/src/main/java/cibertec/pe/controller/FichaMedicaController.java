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

import cibertec.pe.model.FichaMedica;
import cibertec.pe.model.FichaMedicaDetalle;
import cibertec.pe.model.FichaRegistroCompleto;
import cibertec.pe.service.IFichaMedicaService;

@RestController
@RequestMapping("/api/fichaMedica")
public class FichaMedicaController {
	
	@Autowired
	private IFichaMedicaService fichaService;
	
	@GetMapping("/listAllFichaMedica")
	public List<FichaMedica> listarFichaMedica(){
		return fichaService.listarFichasMedicas();
	}
	
	@GetMapping("/findFichaMedica/{id}")
	public Optional<FichaMedica> buscarFichaMedica(@PathVariable int id) {
		return fichaService.buscarFichaMedica(id);
	}
	
	@PostMapping("/createFichaMedica")
	public FichaMedica createFichaMedica(@RequestBody FichaMedica fichaMedica) {
		return fichaService.crearFichaMedica(fichaMedica);
	}
	
	@PutMapping("/editFichaMedica/{id}")
	public String editarFichaMedica(@PathVariable int id,@RequestBody FichaMedica fichaMedica) {
		return fichaService.editarFichaMedica(id, fichaMedica);
	}
	
	@DeleteMapping("/deleteFichaMedica/{id}")
	public String eliminarFichaMedica(@PathVariable int id) {
		return fichaService.eliminarFichaMedica(id);
	}
	
	@GetMapping("/detalleFichaMedica/{id}")
	public FichaMedicaDetalle obtenerDetalle(@PathVariable Integer id) {
	    return fichaService.obtenerFichaConAnimal(id);
	}
	
	@PostMapping("/registrarCompleto")
	public FichaRegistroCompleto registrarCompleto(@RequestBody FichaRegistroCompleto request){
	    return fichaService.registrarCompleto(request);
	}


}





