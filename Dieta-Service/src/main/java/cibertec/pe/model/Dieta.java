package cibertec.pe.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_dieta")
public class Dieta {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int dietaId;
	private String alimento;
	private String cantidad;
	private String frecuencia;
	private LocalDate fechaRegistro = LocalDate.now();
	
	private Integer animalId;
	
	public Dieta() {
	}

	public Dieta(String alimento, String cantidad, String frecuencia, LocalDate fechaRegistro, Integer animalId) {
		this.alimento = alimento;
		this.cantidad = cantidad;
		this.frecuencia = frecuencia;
		this.fechaRegistro = LocalDate.now();
		this.animalId = animalId;
	}

	public int getDietaId() {
		return dietaId;
	}

	public void setDietaId(int dietaId) {
		this.dietaId = dietaId;
	}

	public String getAlimento() {
		return alimento;
	}

	public void setAlimento(String alimento) {
		this.alimento = alimento;
	}

	public String getCantidad() {
		return cantidad;
	}

	public void setCantidad(String cantidad) {
		this.cantidad = cantidad;
	}

	public String getFrecuencia() {
		return frecuencia;
	}

	public void setFrecuencia(String frecuencia) {
		this.frecuencia = frecuencia;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public Integer getAnimalId() {
		return animalId;
	}

	public void setAnimalId(Integer animalId) {
		this.animalId = animalId;
	}

	
	
	
	
}
