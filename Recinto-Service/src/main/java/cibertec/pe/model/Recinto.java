package cibertec.pe.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_recinto")
public class Recinto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int recintoId;
	private String nombre;
	private String tipo;
	private Integer temperatura;
	private Integer humedad;
	private String limpiezaFrecuencia;
	private String observaciones;
	private String estado;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate fechaRegistro = LocalDate.now();
	
	private Integer animalId;
	
	public Recinto() {
	}

	public Recinto(String nombre, String tipo, Integer temperatura, Integer humedad, String limpiezaFrecuencia,
			String observaciones, String estado, LocalDate fechaRegistro, Integer animalId) {
		this.nombre = nombre;
		this.tipo = tipo;
		this.temperatura = temperatura;
		this.humedad = humedad;
		this.limpiezaFrecuencia = limpiezaFrecuencia;
		this.observaciones = observaciones;
		this.estado = estado;
		this.fechaRegistro = LocalDate.now();
		this.animalId = animalId;
	}

	public int getRecintoId() {
		return recintoId;
	}

	public void setRecintoId(int recintoId) {
		this.recintoId = recintoId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Integer getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(Integer temperatura) {
		this.temperatura = temperatura;
	}

	public Integer getHumedad() {
		return humedad;
	}

	public void setHumedad(Integer humedad) {
		this.humedad = humedad;
	}

	public String getLimpiezaFrecuencia() {
		return limpiezaFrecuencia;
	}

	public void setLimpiezaFrecuencia(String limpiezaFrecuencia) {
		this.limpiezaFrecuencia = limpiezaFrecuencia;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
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