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

import cibertec.pe.model.Vacuna;
import cibertec.pe.service.IVacunaService;

@RestController
@RequestMapping("/api/vacuna")
public class VacunaController {
	
	@Autowired
	private IVacunaService vacunaService;
	
	@GetMapping("/listAllVacunas")
	public List<Vacuna> listarVacunas(){
		return vacunaService.listarVacunas();
	}
	
	@GetMapping("/findVacuna/{id}")
	public Optional<Vacuna> buscarVacuna(@PathVariable int id){
		return vacunaService.buscarVacuna(id);
	}
	
	@PostMapping("/createVacuna")
	public Vacuna crearVacuna(@RequestBody Vacuna vacuna) {
		return vacunaService.crearVacuna(vacuna);
	}
	
	@PutMapping("/editVacuna/{id}")
	public String editarVacuna(@PathVariable int id, @RequestBody Vacuna vacuna) {
		return vacunaService.editarVacuna(id, vacuna);
	}
	
	@DeleteMapping("deleteVacuna/{id}")
	public String eliminarCuenta (@PathVariable int id) {
		return vacunaService.eliminarVacuna(id);
	}
	
	@GetMapping("/listByFichaMedica/{fichaMedicaId}")
	public List<Vacuna> listarPorFicha(@PathVariable Integer fichaMedicaId){
		return vacunaService.listarVacunasPorFichaMedica(fichaMedicaId);
	}
	
	

}




