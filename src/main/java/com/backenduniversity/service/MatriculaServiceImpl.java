package com.backenduniversity.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backenduniversity.model.Matricula;
import com.backenduniversity.repository.MatriculaRepository;

@Service
public class MatriculaServiceImpl implements MatriculaService {
	
	@Autowired
	private MatriculaRepository matriculaRepository;

	@Override
	public ArrayList<Matricula> obtenerLasMatriculas() {
		return (ArrayList<Matricula>) matriculaRepository.findAll();
	}

}
