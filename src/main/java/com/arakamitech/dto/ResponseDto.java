package com.arakamitech.dto;

public class ResponseDto<T> {

	private T mensaje;

	public ResponseDto(T mensaje) {
		super();
		this.mensaje = mensaje;
	}

	public T getMensaje() {
		return mensaje;
	}

	public void setMensaje(T mensaje) {
		this.mensaje = mensaje;
	}
	
}
