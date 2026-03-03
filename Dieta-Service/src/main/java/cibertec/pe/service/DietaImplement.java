package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import cibertec.pe.model.Dieta;
import cibertec.pe.repository.IDietaRepository;
import jakarta.jws.WebService;

@Component
@WebService(serviceName = "DietaService")
@Service
public class DietaImplement implements IDietaService{

	@Autowired
	private IDietaRepository dietaRepo;
	
	@Override
	public List<Dieta> listarDieta() {
		return dietaRepo.findAll();
	}

	@Override
	public Optional<Dieta> buscarDieta(int id) {
		return dietaRepo.findById(id);
	}

	@Override
	public Dieta crearDieta(Dieta dieta) {
		return dietaRepo.save(dieta);
	}

	@Override
	public String editarDieta(int id, Dieta dieta) {
		Dieta dt = dietaRepo.findById(id).get();
		if( dt != null) {
			dt.setAlimento(dieta.getAlimento());
			dt.setCantidad(dieta.getCantidad());
			dt.setFrecuencia(dieta.getFrecuencia());
			dt.setAnimalId(dieta.getAnimalId());
			dietaRepo.save(dt);
			return "Dieta editada correctamente";
		} else return "Error";
	}

	@Override
	public String eliminarDieta(int id) {
	    if(dietaRepo.existsById(id)) {
	        dietaRepo.deleteById(id);
	        return "Dieta eliminada correctamente";
	    } else {
	        return "La dieta no existe";
	    }
	}

	@Override
	public List<Dieta> listarDietaPorAnimal(int animalId) {
		return dietaRepo.findByAnimalId(animalId);
	}
}
