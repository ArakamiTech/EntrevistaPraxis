package com.arakamitech.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.arakamitech.dto.ResponseDto;

@Service("CLARO")
public class RecargasClaro implements IRecargasOperador{

	@Override
	public ResponseEntity<ResponseDto<?>> realizarRecarga(String operador, String valor) {
		return ResponseEntity.ok().body(new ResponseDto<>("Se hace la recarga respectiva a claro"));
	}
	
	

}
