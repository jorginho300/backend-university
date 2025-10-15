package com.backenduniversity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backenduniversity.model.Matricula;
import com.backenduniversity.service.MatriculaService;

@RestController
public class MatriculaController {
	
	@Autowired
	private final MatriculaService matriculaService;
	public MatriculaController(MatriculaService matriculaService) {
		this.matriculaService = matriculaService;
	}
	
	@GetMapping("/matri")
	public ResponseEntity<List<Matricula>> matriculas() {
		List<Matricula> matriculasList = matriculaService.obtenerLasMatriculas();
		return ResponseEntity.ok().body(matriculasList);
	}

}
