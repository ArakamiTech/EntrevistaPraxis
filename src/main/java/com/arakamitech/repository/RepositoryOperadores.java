package com.arakamitech.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arakamitech.entity.Operadores;

public interface RepositoryOperadores extends JpaRepository<Operadores, Integer>{
	
	public List<Operadores> findByEstadoOperadores(String estado);

}
