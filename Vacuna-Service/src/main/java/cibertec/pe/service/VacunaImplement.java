package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import cibertec.pe.model.Vacuna;
import cibertec.pe.repository.IVacunaRepository;
import jakarta.jws.WebService;

 @Service
 @WebService
 @Component
public class VacunaImplement implements IVacunaService {

	@Autowired
	private IVacunaRepository vacunaRepo;
	
	@Override
	public List<Vacuna> listarVacunas() {
		return vacunaRepo.findAll();
	}

	@Override
	public Optional<Vacuna> buscarVacuna(int id) {
		return vacunaRepo.findById(id);
	}

	@Override
	public Vacuna crearVacuna(Vacuna vacuna) {
		return vacunaRepo.save(vacuna);
	}

	@Override
	public String editarVacuna(int id, Vacuna vacuna) {
		Vacuna vc = vacunaRepo.findById(id).get();
		if (vc != null) {	
			vc.setNombre(vacuna.getNombre());
			vc.setLote(vacuna.getLote());
			vc.setFechaAplicacion(vacuna.getFechaAplicacion());
			vc.setProximaAplicacion(vacuna.getProximaAplicacion());
			vc.setObservaciones(vacuna.getObservaciones());
			vc.setFechaRegistro(vacuna.getFechaRegistro());
			vacunaRepo.save(vc);
			return "Vacuna editada correctamente";
		} else	return "Error";
	}

	@Override
	public String eliminarVacuna(int id) {
		if(vacunaRepo.existsById(id)) {
			vacunaRepo.deleteById(id);
	        return "Vacuna eliminada correctamente";
	    } else {
	        return "La vacuna no existe";
	    }
	}

	@Override
	public List<Vacuna> listarVacunasPorFichaMedica(int fichaMedicaId) {
		return vacunaRepo.findByFichaMedicaId(fichaMedicaId);
	}

}
 
 
 
 
 
 
