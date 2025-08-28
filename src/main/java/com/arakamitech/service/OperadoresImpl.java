package com.arakamitech.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.arakamitech.dto.ResponseDto;
import com.arakamitech.repository.RepositoryOperadores;

@Service
public class OperadoresImpl implements IOperadores{

	RepositoryOperadores repository;
	
	public OperadoresImpl(RepositoryOperadores repository) {
		super();
		this.repository = repository;
	}



	@Override
	public ResponseEntity<ResponseDto<?>> operadoresActivos() {
		return ResponseEntity.ok().body(new ResponseDto<>(repository.findByEstadoOperadores("ACTIVO")));
	}

}
