package com.calidad_aire.UD.exception;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.calidad_aire.UD.controller.CalidadAireController;


@RestControllerAdvice(assignableTypes = CalidadAireController.class)
public class CalidadAireExceptionHandler {
	
	@ExceptionHandler(Exception.class)
    public ResponseEntity<Response> manejarExcepcionGeneral(Exception ex) {
		return ResponseEntity.status(500).body(new Response ("Ha ocurrido error",500));
    }
	@ExceptionHandler(ContaminanteNoExisteException.class)
    public ResponseEntity<Response> contaminanteNoexiste(ContaminanteNoExisteException ex) {
		return ResponseEntity.status(404).body(new Response (ex.getMessage(),404));
    }
	@ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Response> rutaNoexiste(NoResourceFoundException ex) {
		return ResponseEntity.status(404).body(new Response ("Ruta no encontrada",404));
    }
}
