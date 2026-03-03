package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import cibertec.pe.model.Recinto;
import cibertec.pe.repository.IRecintoRepository;
import jakarta.jws.WebService;

@Component
@WebService
@Service
public class RecintoImplement implements IRecintoService{

	@Autowired
	private IRecintoRepository recintoRepo;
	
	@Override
	public List<Recinto> listRecintos() {
		return recintoRepo.findAll();
	}

	@Override
	public Optional<Recinto> findRecinto(int id) {
		return recintoRepo.findById(id);
	}

	@Override
	public Recinto crearRecinto(Recinto recinto) {
		return recintoRepo.save(recinto);
	}

	@Override
	public String editarRecinto(int id, Recinto recinto) {
		Recinto rc = recintoRepo.findById(id).get();
		if(rc != null) {
			rc.setNombre(recinto.getNombre());
			rc.setTipo(recinto.getTipo());
			rc.setTemperatura(recinto.getTemperatura());
			rc.setHumedad(recinto.getHumedad());
			rc.setLimpiezaFrecuencia(recinto.getLimpiezaFrecuencia());
			rc.setObservaciones(recinto.getObservaciones());
			rc.setEstado(recinto.getEstado());
			rc.setAnimalId(recinto.getAnimalId());
			recintoRepo.save(rc);
			return "Recinto editado correctamente";
		}else return "Error";
	}

	@Override
	public String eliminarRecinto(int id) {		
		if(recintoRepo.existsById(id)) {
			recintoRepo.deleteById(id);
	        return "Recinto eliminado correctamente";
	    } else {
	        return "El recinto no existe";
	    }
	}

	@Override
	public List<Recinto> listarRecintoPorAnimal(int animalId) {
		return recintoRepo.findByAnimalId(animalId);
	}

}
