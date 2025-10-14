package com.backenduniversity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backenduniversity.model.Curso;
import com.backenduniversity.service.CursoService;

@RestController
public class CursoController {
	
	@Autowired
	private final CursoService cursoService;
	public CursoController (CursoService cursoService) {
		this.cursoService = cursoService;
	}
	
	@GetMapping("/curs")
	public ResponseEntity<List<Curso>> cursos() {
		List<Curso> cursoList = cursoService.listarCursos();
		return ResponseEntity.ok().body(cursoList);
	}

}
