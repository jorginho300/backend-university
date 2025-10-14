package com.backenduniversity.repository;

import com.backenduniversity.model.Profesor;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


public interface ProfesorRepository extends JpaRepository<Profesor, Long> {

}
