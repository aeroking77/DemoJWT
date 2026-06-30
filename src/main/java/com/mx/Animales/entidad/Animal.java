package com.mx.Animales.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // Indice que esta clase hace referencia a una tabla o entidad de la base de datos
@Table(name = "ANIMALES") // indica a que tabla hara referencia en la base de datos
public class Animal {
	@Id // indica que atributo hace referencia a la primary key de la tabla
	@Column(name = "ID_ANIMAL") // indice el nombre del campo de tabla al cual hara referencia
	private int idAnimal;
	private String nombre;
	private String especie;
	private int edad;
	private String sexo;
	private double peso;
	private String pais;

	public Animal() {
	}

	public Animal(int idAnimal, String nombre, String especie, int edad, String sexo, double peso, String pais) {
		this.idAnimal = idAnimal;
		this.nombre = nombre;
		this.especie = especie;
		this.edad = edad;
		this.sexo = sexo;
		this.peso = peso;
		this.pais = pais;
	}

	@Override
	public String toString() {
		return "Animal [idAnimal=" + idAnimal + ", nombre=" + nombre + ", especie=" + especie + ", edad=" + edad
				+ ", sexo=" + sexo + ", peso=" + peso + ", pais=" + pais + "]\n";
	}

	public int getIdAnimal() {
		return idAnimal;
	}

	public void setIdAnimal(int idAnimal) {
		this.idAnimal = idAnimal;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

}
