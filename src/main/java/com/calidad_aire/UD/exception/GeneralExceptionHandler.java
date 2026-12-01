package com.calidad_aire.UD.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
public class GeneralExceptionHandler {

	@ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Response> rutaNoexiste(NoResourceFoundException ex) {
		return ResponseEntity.status(404).body(new Response ("Ruta no encontrada",404));
    }
}
