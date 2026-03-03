package cibertec.pe.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import cibertec.pe.entity.AnimalDetalle;
import cibertec.pe.entity.Empleado;
import cibertec.pe.entity.Medicamento;
import cibertec.pe.entity.Vacuna;
import cibertec.pe.feignclient.EmpleadoFeignClient;
import cibertec.pe.feignclient.FaunaFeignClient;
import cibertec.pe.feignclient.MedicamentoFeignClient;
import cibertec.pe.feignclient.VacunaFeignClient;
import cibertec.pe.model.FichaMedica;
import cibertec.pe.model.FichaMedicaDetalle;
import cibertec.pe.model.FichaRegistroCompleto;
import cibertec.pe.repository.IFichaMedicaRepository;
import jakarta.jws.WebService;

@Service
@WebService
@Component
public class FichaMedicaImplement implements IFichaMedicaService {
	
	@Autowired
	private IFichaMedicaRepository fichaRepo;
	
	@Autowired
    private FaunaFeignClient faunaFeign;
	
	@Autowired
	private VacunaFeignClient vacunaFeign;
	
	@Autowired
	private MedicamentoFeignClient medicamentoFeign;
	
	@Autowired
	private EmpleadoFeignClient empleadoFeign;
	
	@Override
	public List<FichaMedica> listarFichasMedicas() {
		return fichaRepo.findAll();
	}

	@Override
	public Optional<FichaMedica> buscarFichaMedica(int id) {
		return fichaRepo.findById(id);
	}

	@Override
	public FichaMedica crearFichaMedica(FichaMedica ficha) {
		return fichaRepo.save(ficha);
	}

	@Override
	public String editarFichaMedica(int id, FichaMedica fichaMedica) {
		FichaMedica fm = fichaRepo.findById(id).get();
		if (fm != null) {	
			fm.setFechaRegistro(fichaMedica.getFechaRegistro());
			fm.setDiagnostico(fichaMedica.getDiagnostico());
			fm.setTratamiento(fichaMedica.getTratamiento());
			fm.setObservaciones(fichaMedica.getObservaciones());
			fichaRepo.save(fm);
			return "Ficha médica editada correctamente";
		} else	return "Error";
	}

	@Override
	public String eliminarFichaMedica(int id) {
		if(fichaRepo.existsById(id)) {
			fichaRepo.deleteById(id);
	        return "Ficha Medcia eliminada correctamente";
	    } else {
	        return "La Ficha Medica no existe";
	    }
	}
	
	@Override
	public FichaMedicaDetalle obtenerFichaConAnimal(Integer fichaId) {
	    FichaMedica ficha = fichaRepo.findById(fichaId)
	            .orElseThrow(() -> new RuntimeException("Ficha no encontrada"));

	    AnimalDetalle animal = faunaFeign.obtenerDetalle(ficha.getAnimalId());

	    List<Vacuna> vacunas = vacunaFeign.listarPorFicha(fichaId);
 
	    List<Medicamento> medicamentos = medicamentoFeign.listarPorFicha(fichaId);
	    
	    Empleado empleados = empleadoFeign.obtenerEmpleado(ficha.getEmpleadoId());

	    FichaMedicaDetalle completa = new FichaMedicaDetalle();
	    completa.setFichaMedica(ficha);
	    completa.setAnimalDetalle(animal);
	    completa.setEmpleado(empleados);
	    completa.setVacuna(vacunas);
	    completa.setMedicamento(medicamentos);

	    return completa;
	}

	@Override
	public FichaRegistroCompleto registrarCompleto(FichaRegistroCompleto request) {
		
	    FichaMedica fichaGuardada =
	            fichaRepo.save(request.getFichaMedica());

	    Integer fichaId = fichaGuardada.getFichaMedicaId();

	    List<Vacuna> vacunasGuardadas = new ArrayList<>();
	    List<Medicamento> medicamentosGuardados = new ArrayList<>();

	    for(Vacuna v : request.getVacunas()){

	        v.setFichaMedicaId(fichaId);

	        Vacuna vacunaGuardada =
	                vacunaFeign.registrarVacuna(v);

	        vacunasGuardadas.add(vacunaGuardada);
	    }

	    for(Medicamento m : request.getMedicamentos()){

	        m.setFichaMedicaId(fichaId);

	        Medicamento medicamentoGuardado =
	                medicamentoFeign.registrarMedicamento(m);

	        medicamentosGuardados.add(medicamentoGuardado);
	    }

	    FichaRegistroCompleto completa =
	            new FichaRegistroCompleto();

	    completa.setFichaMedica(fichaGuardada);

	    completa.setVacunas(vacunasGuardadas);
	    completa.setMedicamentos(medicamentosGuardados);

	    return completa;
	}
	


}





