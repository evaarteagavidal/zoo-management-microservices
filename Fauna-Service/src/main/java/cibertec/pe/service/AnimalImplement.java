package cibertec.pe.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import cibertec.pe.entity.Dieta;
import cibertec.pe.entity.Recinto;
import cibertec.pe.feignclient.DietaFeignClient;
import cibertec.pe.feignclient.RecintoFeignClient;
import cibertec.pe.model.Animal;
import cibertec.pe.model.AnimalDetalle;
import cibertec.pe.model.AnimalRegistroCompleto;
import cibertec.pe.model.Especie;
import cibertec.pe.model.Evolucion;
import cibertec.pe.repository.IAnimalRepository;
import cibertec.pe.repository.IEspecieRepository;
import cibertec.pe.repository.IEvolucionRepository;
import jakarta.jws.WebService;

@Service
@WebService
@Component
public class AnimalImplement implements IAnimalService {
	
	@Autowired
	private IAnimalRepository animalRepo;
	
	@Autowired
	private IEspecieRepository especieRepo;

	@Autowired
	private IEvolucionRepository evolucionRepo;
	
	@Autowired
	private DietaFeignClient dietaFeign;
	
	@Autowired
	private RecintoFeignClient recintoFeign;

	@Override
	public List<Animal> listarAnimales() {
		return animalRepo.findAll();
	}

	@Override
	public Optional<Animal> buscarAnimal(int id) {
		return animalRepo.findById(id);
	}

	@Override
	public Animal crearAnimal(Animal animal) {
		return animalRepo.save(animal);
	}

	@Override
	public String editarAnimal(int id, Animal animal) {
		Animal anl = animalRepo.findById(id).get();
		if(anl != null) {	
			anl.setNombre(animal.getNombre());
			anl.setSexo(animal.getSexo());
			anl.setFechaNacimiento(animal.getFechaNacimiento());
			anl.setEspecieId(animal.getEspecieId());
			animalRepo.save(anl);
			return "Animal editado correctamente";
		}else return "Error";	
		
	}
	
	@Override
	public String eliminarAnimal(int id) {
		if(animalRepo.existsById(id)) {
			animalRepo.deleteById(id);
	        return "Animal eliminado correctamente";
	    } else {
	        return "El animal no existe";
	    }
	}

	@Override
	public List<Animal> listarAnimalesPorEspecie(int id) {
		return animalRepo.findByEspecieId(id);
	}

	@Override
	public AnimalDetalle obtenerDetalleAnimal(Integer animalId) {
	    Animal animal = animalRepo.findById(animalId)
	            .orElseThrow(() -> new RuntimeException("Animal no encontrado"));

	    Especie especie = especieRepo
	            .findById(animal.getEspecieId())
	            .orElse(null);

	    Evolucion evolucion = evolucionRepo
	            .findTopByAnimalIdOrderByFechaRegistroDesc(animalId);
	    
	    List<Dieta> dieta = dietaFeign.listarPorAnimal(animalId);
	    List<Recinto> recinto = recintoFeign.listarPorAnimal(animalId);

	    AnimalDetalle detalle = new AnimalDetalle();
	    detalle.setAnimal(animal);
	    detalle.setEspecie(especie);
	    detalle.setEvolucion(evolucion);
	    detalle.setDieta(dieta);
	    detalle.setRecinto(recinto);

	    return detalle;
	}
	
	@Override
	public AnimalRegistroCompleto registrarCompleto(AnimalRegistroCompleto request) {

	    Animal animalGuardado = animalRepo.save(request.getAnimal());
	    
	    Integer animalId = animalGuardado.getAnimalId();

	    List<Dieta> dietasGuardadas = new ArrayList<>();
	    List<Recinto> recintosGuardados = new ArrayList<>();

	    for (Dieta d : request.getDietas()) {
	        d.setAnimalId(animalId);

	        Dieta dietaGuardada = dietaFeign.registrarDieta(d);
	        dietasGuardadas.add(dietaGuardada);
	    }

	    for (Recinto r : request.getRecintos()) {
	        r.setAnimalId(animalId);

	        Recinto recintoGuardado = recintoFeign.registrarRecinto(r);
	        recintosGuardados.add(recintoGuardado);
	    }

	    AnimalRegistroCompleto respuesta = new AnimalRegistroCompleto();
	    respuesta.setAnimal(animalGuardado);
	    respuesta.setDietas(dietasGuardadas);
	    respuesta.setRecintos(recintosGuardados);

	    return respuesta;
	}

}
