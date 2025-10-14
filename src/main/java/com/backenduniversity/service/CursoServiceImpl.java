package com.backenduniversity.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backenduniversity.model.Curso;
import com.backenduniversity.repository.CursoRepository;

@Service
public class CursoServiceImpl implements CursoService {
	
	@Autowired
	private CursoRepository cursoRepository;

	@Override
	public ArrayList<Curso> listarCursos() {
		return (ArrayList<Curso>) cursoRepository.findAll();
	}

}
