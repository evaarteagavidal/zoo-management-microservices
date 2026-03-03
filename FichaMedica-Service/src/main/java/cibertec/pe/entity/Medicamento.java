package cibertec.pe.entity;

import java.time.LocalDate;

public class Medicamento {
	
	private Integer medicamentoId;
	private String nombre;
	private String dosis;
	private String viaAdministracion;
	private LocalDate fechaAdministracion;
	private String observaciones;
	private LocalDate fechaRegistro = LocalDate.now();
	
	private Integer fichaMedicaId;
	

	public Integer getMedicamentoId() {
		return medicamentoId;
	}

	public void setMedicamentoId(Integer medicamentoId) {
		this.medicamentoId = medicamentoId;
	}

	public void setFichaMedicaId(Integer fichaMedicaId) {
		this.fichaMedicaId = fichaMedicaId;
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

	public int getFichaMedicaId() {
		return fichaMedicaId;
	}

	public void setFichaMedicaId(int fichaMedicaId) {
		this.fichaMedicaId = fichaMedicaId;
	}

	
	

}
