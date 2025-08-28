package com.arakamitech.service;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.arakamitech.dto.ResponseDto;

@Service
public class RecargasImpl implements IRecargas{

	Map<String, IRecargasOperador> iRecargasOperador;
	
	public RecargasImpl(Map<String, IRecargasOperador> iRecargasOperador) {
		super();
		this.iRecargasOperador = iRecargasOperador;
	}



	@Override
	public ResponseEntity<ResponseDto<?>> realizarRecarga(String operador, String valor) {
		IRecargasOperador recargas = iRecargasOperador.get(operador);
		if(recargas != null) {
			
		}
		return null;
	}

}
