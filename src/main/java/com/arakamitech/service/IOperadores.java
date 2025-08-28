package com.arakamitech.service;

import org.springframework.http.ResponseEntity;

import com.arakamitech.dto.ResponseDto;

public interface IOperadores {

	ResponseEntity<ResponseDto<?>> operadoresActivos();
	
}
