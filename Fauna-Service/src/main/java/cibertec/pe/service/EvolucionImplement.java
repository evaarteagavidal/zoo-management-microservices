package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import cibertec.pe.model.Evolucion;
import cibertec.pe.repository.IEvolucionRepository;
import jakarta.jws.WebService;

@Service
@WebService
@Component
public class EvolucionImplement implements IEvolucionService{
	
	@Autowired
	private IEvolucionRepository evolucionRepo;

	@Override
	public List<Evolucion> listarEvoluciones() {
		return evolucionRepo.findAll();
	}

	@Override
	public Optional<Evolucion> buscarEvolucion(int id) {
		return evolucionRepo.findById(id);
	}

	@Override
	public Evolucion crearEvolucion(Evolucion evolucion) {
		return evolucionRepo.save(evolucion);
	}

	@Override
	public String editarEvolucion(int id, Evolucion evolucion) {
		Evolucion evl = evolucionRepo.findById(id).get();
		if(evl != null) {	
			evl.setFechaEvolucion(evolucion.getFechaEvolucion());
			evl.setPeso(evolucion.getPeso());
			evl.setTalla(evolucion.getTalla());
			evl.setAlimentacion(evolucion.getAlimentacion());
			evl.setComportamiento(evolucion.getComportamiento());
			evl.setAnimalId(evolucion.getAnimalId());
			evolucionRepo.save(evl);
			return "Evolucion editada correctamente";
		} else return "Error";
	}

	@Override
	public String eliminarEvolucion(int id) {
		evolucionRepo.deleteById(id);
		if(evolucionRepo.existsById(id)) {
			evolucionRepo.deleteById(id);
	        return "Evolucion eliminada correctamente";
	    } else {
	        return "La evolucion no existe";
	    }
	}

	@Override
	public List<Evolucion> listarEvolucionesPorAnimal(int id) {
		return evolucionRepo.findByAnimalId(id);
	}
	
	

}
