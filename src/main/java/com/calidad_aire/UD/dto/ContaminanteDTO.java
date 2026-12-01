package com.calidad_aire.UD.dto;

public class ContaminanteDTO {
	private String nombre;
	private String estado;
	private double promedioAcumulado;
	private String descripcion;
	public ContaminanteDTO(String nombre, String estado, double promedioAcumulado, String descripcion) {
		this.nombre = nombre;
		this.estado = estado;
		this.promedioAcumulado = promedioAcumulado;
		this.descripcion = descripcion;
	}
	public ContaminanteDTO() {

	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public double getPromedioAcumulado() {
		return promedioAcumulado;
	}
	public void setPromedioAcumulado(double promedioAcumulado) {
		this.promedioAcumulado = promedioAcumulado;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
