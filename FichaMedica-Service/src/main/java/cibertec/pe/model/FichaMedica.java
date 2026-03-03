package cibertec.pe.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_fichaMedica")
public class FichaMedica {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer fichaMedicaId;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate fechaRegistro = LocalDate.now();
	private String diagnostico;
	private String tratamiento;
	private String observaciones;
	
	private Integer animalId;
	private int empleadoId;
	
	public FichaMedica() {
	}

	public FichaMedica(LocalDate fechaRegistro, String diagnostico, String tratamiento, String observaciones,
			Integer animalId, int empleadoId) {
		this.fechaRegistro = LocalDate.now();
		this.diagnostico = diagnostico;
		this.tratamiento = tratamiento;
		this.observaciones = observaciones;
		this.animalId = animalId;
		this.empleadoId = empleadoId;
	}

	public Integer getFichaMedicaId() {
		return fichaMedicaId;
	}

	public void setFichaMedicaId(Integer fichaMedicaId) {
		this.fichaMedicaId = fichaMedicaId;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public String getDiagnostico() {
		return diagnostico;
	}

	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}

	public String getTratamiento() {
		return tratamiento;
	}

	public void setTratamiento(String tratamiento) {
		this.tratamiento = tratamiento;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public Integer getAnimalId() {
		return animalId;
	}

	public void setAnimalId(Integer animalId) {
		this.animalId = animalId;
	}

	public int getEmpleadoId() {
		return empleadoId;
	}

	public void setEmpleadoId(int empleadoId) {
		this.empleadoId = empleadoId;
	}

	

}
