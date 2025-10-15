package com.backenduniversity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backenduniversity.model.Estudiante;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long>{

}
