package com.backenduniversity.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Matricula {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_matricula")
	private long id;
	@Column(name = "fecha_matricula", columnDefinition = "DATE")
	private LocalDate fechaMatricula;
	@Column(name = "estado")
	private String estado;
	@ManyToOne
	@JoinColumn(name = "id_estudiante")
	private Estudiante estudiantes;
	public Estudiante getEstudiantes() {
		return estudiantes;
	}

	public void setEstudiantes(Estudiante estudiantes) {
		this.estudiantes = estudiantes;
	}

	@ManyToOne
	@JoinColumn(name = "id_curso")
	private Curso cursos;
	public Matricula() {

	}
	
	public Matricula(long id, LocalDate fechaMatricula, String estado) {
		this.id = id;
		this.fechaMatricula = fechaMatricula;
		this.estado = estado;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public LocalDate getFechaMatricula() {
		return fechaMatricula;
	}

	public void setFechaMatricula(LocalDate fechaMatricula) {
		this.fechaMatricula = fechaMatricula;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	@Override
	public String toString() {
		return "Matricula [id=" + id + ", fechaMatricula=" + fechaMatricula + ", estado=" + estado + "]";
	}
		
}
