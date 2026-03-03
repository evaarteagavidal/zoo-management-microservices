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

import cibertec.pe.model.Animal;
import cibertec.pe.model.AnimalDetalle;
import cibertec.pe.model.AnimalRegistroCompleto;
import cibertec.pe.service.IAnimalService;

@RestController
@RequestMapping("/api/fauna/animal")
public class AnimalController {
	
	@Autowired
	private IAnimalService animalService;
	
	@GetMapping("/listAllAnimals")
	public List<Animal> listarAnimales(){
		return animalService.listarAnimales();
	}
	
	@GetMapping("/findAnimal/{id}")
	public Optional<Animal> buscarAnimal(@PathVariable int id) {
		return animalService.buscarAnimal(id);
	}
	
	@PostMapping("/createAnimal")
	public Animal crearAnimal(@RequestBody Animal animal) {
		return animalService.crearAnimal(animal);
	}
	
	@PutMapping("/editAnimal/{id}")
	public String editarAnimal(@PathVariable int id, @RequestBody Animal animal) {
		return animalService.editarAnimal(id, animal);
	}
	
	@DeleteMapping("/deleteAnimal/{id}")
	public String eliminarAnimal(@PathVariable int id) {
		return animalService.eliminarAnimal(id);
	}
	
	@GetMapping("/listAnimalsBySpecies/{idEspecie}")
	public List<Animal> listarAnimalesPorEspecie(@PathVariable int idEspecie){
		return animalService.listarAnimalesPorEspecie(idEspecie);
	}

	@GetMapping("/detalle/{id}")
	public AnimalDetalle obtenerDetalle(@PathVariable Integer id) {
	    return animalService.obtenerDetalleAnimal(id);
	}
	
	@PostMapping("/registrarCompleto")
    public AnimalRegistroCompleto registrarCompleto(@RequestBody AnimalRegistroCompleto request){
        return animalService.registrarCompleto(request);

    }

}



