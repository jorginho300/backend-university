package com.backenduniversity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backenduniversity.model.Matricula;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

}
