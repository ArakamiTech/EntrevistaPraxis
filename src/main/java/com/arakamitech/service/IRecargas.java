package com.arakamitech.service;

import org.springframework.http.ResponseEntity;

import com.arakamitech.dto.ResponseDto;

public interface IRecargas {
	
	ResponseEntity<ResponseDto<?>> realizarRecarga(String operador, String valor);

}
