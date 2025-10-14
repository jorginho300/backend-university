package com.backenduniversity.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Curso {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_curso")
	private long id_curso;
	@Column(name = "nombre_curso")
	private String nombre_curso;
	@Column(name = "creditos")
	private int creditos;
	public Curso() {
		
	}
	public Curso(long id_curso, String nombre_curso, int creditos) {
		this.id_curso = id_curso;
		this.nombre_curso = nombre_curso;
		this.creditos = creditos;
	}
	public long getId_curso() {
		return id_curso;
	}
	public void setId_curso(long id_curso) {
		this.id_curso = id_curso;
	}
	public String getNombre_curso() {
		return nombre_curso;
	}
	public void setNombre_curso(String nombre_curso) {
		this.nombre_curso = nombre_curso;
	}
	public int getCreditos() {
		return creditos;
	}
	public void setCreditos(int creditos) {
		this.creditos = creditos;
	}
	@Override
	public String toString() {
		return "Curso [id_curso=" + id_curso + ", nombre_curso=" + nombre_curso + ", creditos=" + creditos + "]";
	}
	
	
	
}
