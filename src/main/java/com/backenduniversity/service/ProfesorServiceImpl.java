package com.backenduniversity.service;

import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.backenduniversity.model.Profesor;
import com.backenduniversity.repository.ProfesorRepository;

@Service
public class ProfesorServiceImpl implements ProfesorService{

	
	@Autowired
	private ProfesorRepository profesorRepository;
	
	@Override
	public ArrayList<Profesor> listarProfesores() {
		return (ArrayList<Profesor>) profesorRepository.findAll();
		
	}

}
