package com.backenduniversity.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backenduniversity.model.Estudiante;
import com.backenduniversity.repository.EstudianteRepository;

@Service
public class EstudianteServiceImpl implements EstudianteService {
	
	@Autowired
	private EstudianteRepository estudianteRepository;

	@Override
	public ArrayList<Estudiante> listarEstudiantes() {
		return (ArrayList<Estudiante>) estudianteRepository.findAll();
	}

}
