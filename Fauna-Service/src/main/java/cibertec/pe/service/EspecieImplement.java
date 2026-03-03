package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import cibertec.pe.model.Especie;
import cibertec.pe.repository.IEspecieRepository;
import jakarta.jws.WebService;

@Service
@WebService 
@Component
public class EspecieImplement implements IEspecieService{
	
	@Autowired
	private IEspecieRepository especieRepo;

	@Override
	public List<Especie> listarEspecies() {
		return especieRepo.findAll();
	}

	@Override
	public Optional<Especie> buscarEspecie(int id) {
		return especieRepo.findById(id);
	}

	@Override
	public Especie crearEspecie(Especie especie) {
		return especieRepo.save(especie);
	}

	@Override
	public String editarEspecie(int id, Especie especie) {
		Especie spc = especieRepo.findById(id).get();
		if(spc != null) {	
			spc.setNombreComun(especie.getNombreComun());
			spc.setNombreCientifico(especie.getNombreCientifico());
			spc.setCategoria(especie.getCategoria());
			spc.setEstadoConservacion(especie.getEstadoConservacion());
			spc.setObservaciones(especie.getObservaciones());
			especieRepo.save(spc);
			return "Especie editada correctamente";
		} else return "Error";
	}

	@Override
	public String eliminarEspecie(int id) {
		especieRepo.deleteById(id);
		if(especieRepo.existsById(id)) {
			especieRepo.deleteById(id);
	        return "Especie eliminada correctamente";
	    } else {
	        return "La especie no existe";
	    }
	}

}
