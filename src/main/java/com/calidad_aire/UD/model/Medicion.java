package com.calidad_aire.UD.model;

import java.time.LocalDateTime;

public class Medicion {
	private String contaminante;
	private double valor;
	private LocalDateTime fechaInicio;
	private LocalDateTime fechaFinal;
	
	public Medicion() {
	}

	public Medicion(String contaminante, double valor, LocalDateTime fechaInicio, LocalDateTime fechaFinal) {
		this.contaminante = contaminante;
		this.valor = valor;
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
	}

	public String getContaminante() {
		return contaminante;
	}

	public void setContaminante(String contaminante) {
		this.contaminante = contaminante;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public LocalDateTime getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDateTime fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDateTime getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(LocalDateTime fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	
	
}
