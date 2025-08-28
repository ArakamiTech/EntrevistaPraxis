package com.arakamitech.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Operadores {

    @Id
    private Integer idOperadores;

    private String nombreOperadores;
    private String estadoOperadores;
    private Integer comisionesIdComisiones;
	public Integer getIdOperadores() {
		return idOperadores;
	}
	public void setIdOperadores(Integer idOperadores) {
		this.idOperadores = idOperadores;
	}
	public String getNombreOperadores() {
		return nombreOperadores;
	}
	public void setNombreOperadores(String nombreOperadores) {
		this.nombreOperadores = nombreOperadores;
	}
	public String getEstadoOperadores() {
		return estadoOperadores;
	}
	public void setEstadoOperadores(String estadoOperadores) {
		this.estadoOperadores = estadoOperadores;
	}
	public Integer getComisionesIdComisiones() {
		return comisionesIdComisiones;
	}
	public void setComisionesIdComisiones(Integer comisionesIdComisiones) {
		this.comisionesIdComisiones = comisionesIdComisiones;
	}
	public Operadores(Integer idOperadores, String nombreOperadores, String estadoOperadores,
			Integer comisionesIdComisiones) {
		super();
		this.idOperadores = idOperadores;
		this.nombreOperadores = nombreOperadores;
		this.estadoOperadores = estadoOperadores;
		this.comisionesIdComisiones = comisionesIdComisiones;
	}
	public Operadores() {
		super();
		// TODO Auto-generated constructor stub
	}


}
