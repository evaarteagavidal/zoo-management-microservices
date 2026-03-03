package cibertec.pe.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_vacuna")
public class Vacuna {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer vacunaId;
	private String nombre;
	private String lote;
	private LocalDate fechaAplicacion;
	private LocalDate proximaAplicacion;
	private String observaciones;
	private LocalDate fechaRegistro = LocalDate.now();
	
	private Integer fichaMedicaId;

	public Vacuna() {
	}

	public Vacuna(String nombre, String lote, LocalDate fechaAplicacion, LocalDate proximaAplicacion,
			String observaciones, LocalDate fechaRegistro, Integer fichaMedicaId) {
		this.nombre = nombre;
		this.lote = lote;
		this.fechaAplicacion = fechaAplicacion;
		this.proximaAplicacion = proximaAplicacion;
		this.observaciones = observaciones;
		this.fechaRegistro = LocalDate.now();
		this.fichaMedicaId = fichaMedicaId;
	}

	public Integer getVacunaId() {
		return vacunaId;
	}

	public void setVacunaId(Integer vacunaId) {
		this.vacunaId = vacunaId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getLote() {
		return lote;
	}

	public void setLote(String lote) {
		this.lote = lote;
	}

	public LocalDate getFechaAplicacion() {
		return fechaAplicacion;
	}

	public void setFechaAplicacion(LocalDate fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	public LocalDate getProximaAplicacion() {
		return proximaAplicacion;
	}

	public void setProximaAplicacion(LocalDate proximaAplicacion) {
		this.proximaAplicacion = proximaAplicacion;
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
