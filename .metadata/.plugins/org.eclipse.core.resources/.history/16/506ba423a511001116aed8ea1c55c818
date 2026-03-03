package cibertec.pe.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_medicamento")
public class Medicamento {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer medicamentoId;
	private String nombre;
	private String dosis;
	private String viaAdministracion;
	private LocalDate fechaAdministracion;
	private String observaciones;
	private LocalDate fechaRegistro = LocalDate.now();
	
	private Integer fichaMedicaId;
	
	public Medicamento() {
	}

	public Medicamento(String nombre, String dosis, String viaAdministracion, LocalDate fechaAdministracion,
			String observaciones, LocalDate fechaRegistro, Integer fichaMedicaId) {
		this.nombre = nombre;
		this.dosis = dosis;
		this.viaAdministracion = viaAdministracion;
		this.fechaAdministracion = fechaAdministracion;
		this.observaciones = observaciones;
		this.fechaRegistro = LocalDate.now();
		this.fichaMedicaId = fichaMedicaId;
	}

	public Integer getMedicamentoId() {
		return medicamentoId;
	}

	public void setMedicamentoId(Integer medicamentoId) {
		this.medicamentoId = medicamentoId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDosis() {
		return dosis;
	}

	public void setDosis(String dosis) {
		this.dosis = dosis;
	}

	public String getViaAdministracion() {
		return viaAdministracion;
	}

	public void setViaAdministracion(String viaAdministracion) {
		this.viaAdministracion = viaAdministracion;
	}

	public LocalDate getFechaAdministracion() {
		return fechaAdministracion;
	}

	public void setFechaAdministracion(LocalDate fechaAdministracion) {
		this.fechaAdministracion = fechaAdministracion;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public Integer getFichaMedicaId() {
		return fichaMedicaId;
	}

	public void setFichaMedicaId(Integer fichaMedicaId) {
		this.fichaMedicaId = fichaMedicaId;
	}

	
	
	

}
