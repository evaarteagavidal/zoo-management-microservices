package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import cibertec.pe.model.Medicamento;
import cibertec.pe.repository.IMedicamentoRepository;
import jakarta.jws.WebService;

@Service
@WebService
@Component
public class MedicamentoImplement implements IMedicamentoService {

	@Autowired
	private IMedicamentoRepository medicamentoRepo;
	
	@Override
	public List<Medicamento> listarMedicamentos() {
		return medicamentoRepo.findAll();
	}

	@Override
	public Optional<Medicamento> buscarMedicamento(int id) {
		return medicamentoRepo.findById(id);
	}

	@Override
	public Medicamento crearMedicamento(Medicamento medicamento) {
		return medicamentoRepo.save(medicamento);
	}

	@Override
	public String editarMedicamento(int id, Medicamento medicamento) {
		Medicamento md = medicamentoRepo.findById(id).get();
		if (md != null) {	
			md.setNombre(medicamento.getNombre());
			md.setDosis(medicamento.getDosis());
			md.setViaAdministracion(medicamento.getViaAdministracion());
			md.setFechaAdministracion(medicamento.getFechaAdministracion());
			md.setObservaciones(medicamento.getObservaciones());
			md.setFechaRegistro(medicamento.getFechaRegistro());
			medicamentoRepo.save(md);
			return "Medicamento editado correctamente";
		} else return "Error";
	}

	@Override
	public String eliminarMedicamento(int id) {
		if(medicamentoRepo.existsById(id)) {
			medicamentoRepo.deleteById(id);
	        return "Medicamento eliminado correctamente";
	    } else {
	        return "El medicamento no existe";
	    }
	}

	@Override
	public List<Medicamento> listarMedicamentosPorFichaMedica(Integer fichaMedicaId) {
		return medicamentoRepo.findByFichaMedicaId(fichaMedicaId);
	}

}
