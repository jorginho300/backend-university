package com.backenduniversity.controller;
import com.backenduniversity.model.Profesor;
import com.backenduniversity.service.ProfesorService;
import com.backenduniversity.service.ProfesorServiceImpl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfesorController {
	@Autowired
	private final ProfesorService profesorService;
	public ProfesorController(ProfesorService profesorService) {
		this.profesorService = profesorService;
	}
	
	@GetMapping("/profeso")
	public ResponseEntity<List<Profesor>> profes() {
		List<Profesor> profesList = profesorService.listarProfesores();
		return ResponseEntity.ok().body(profesList);
	}


	
	
}
