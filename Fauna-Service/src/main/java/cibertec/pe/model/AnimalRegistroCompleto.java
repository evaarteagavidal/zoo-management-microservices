package cibertec.pe.model;

import java.util.List;

import cibertec.pe.entity.Dieta;
import cibertec.pe.entity.Recinto;

public class AnimalRegistroCompleto {
	
	private Animal animal;
	private List<Recinto> recintos;
	private List<Dieta> dietas;
	public Animal getAnimal() {
		return animal;
	}
	public void setAnimal(Animal animal) {
		this.animal = animal;
	}
	public List<Recinto> getRecintos() {
		return recintos;
	}
	public void setRecintos(List<Recinto> recintos) {
		this.recintos = recintos;
	}
	public List<Dieta> getDietas() {
		return dietas;
	}
	public void setDietas(List<Dieta> dietas) {
		this.dietas = dietas;
	}
	
	
}

