package com.arakamitech.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arakamitech.dto.ResponseDto;
import com.arakamitech.service.IOperadores;
import com.arakamitech.service.IRecargas;

@RestController
@RequestMapping("recargas")
public class RecargasController {
	
	IOperadores iOperadores;
	IRecargas iRecargas;
	
	public RecargasController(IOperadores iOperadores, IRecargas iRecargas) {
		super();
		this.iOperadores = iOperadores;
		this.iRecargas = iRecargas;
	}

	@GetMapping("operadoresactivos")
	public ResponseEntity<ResponseDto<?>> operadoresActivos(){
		return iOperadores.operadoresActivos();
	}
	
	@PostMapping("realizarRecarga")
	public ResponseEntity<ResponseDto<?>> realizarRecarga(String operador, String valor){
		return null;
	}
	
	@GetMapping("reporteComisiones")
	public ResponseEntity<ResponseDto<?>> opereporteComisionesradoresActivos(){
		return null;
	}

}
