package com.backenduniversity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backenduniversity.model.Estudiante;
import com.backenduniversity.service.EstudianteService;

@RestController
public class EstudianteController {
	
	@Autowired
	private final EstudianteService estudianteService;
	public EstudianteController(EstudianteService estudianteService) {
		this.estudianteService = estudianteService;
	}
	
	@GetMapping("/estudiantes")
	public ResponseEntity<List<Estudiante>> estudiantes(){
		List<Estudiante> estudiantesList = estudianteService.listarEstudiantes();
		return ResponseEntity.ok().body(estudiantesList);
	}

}
