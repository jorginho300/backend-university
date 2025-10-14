package com.backenduniversity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backenduniversity.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long>{

}
