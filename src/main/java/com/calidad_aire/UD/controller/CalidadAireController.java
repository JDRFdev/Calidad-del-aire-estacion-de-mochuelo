package com.calidad_aire.UD.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.calidad_aire.UD.dto.ContaminanteDTO;
import com.calidad_aire.UD.service.CalidadAireService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="Calidad del Aire", description = "Endpoints para ver estadisticas relacionadas a la calidad del aire en la estacion Mochuelo en la localidad de Ciudad Bolivar")
@RestController
@RequestMapping("/calidad_aire")
public class CalidadAireController {
	final CalidadAireService service=new CalidadAireService();
	
	@GetMapping("/autores")
	@Operation(summary = "Trae los autores de la Api")
	public Map<Integer, String>  autores() {
		Map<Integer, String> intregrantes=new HashMap<Integer, String>();
		
		intregrantes.put(1, "Juan Dabid Rodriguez Fonseca - 20241578204");
		intregrantes.put(2, "Mary Leany Vaquiro Cardozo - 20241578069");
		intregrantes.put(3, "Angelo Felipe Salamanca Vargas - 20241578167");

		return intregrantes;
	}
	
	@Operation(summary = "Trae datos estadisticos segun el tipo de contaminacion, el cual puede ser SO2, NO2 Y PM2.5")
	@GetMapping("/contaminante{contaminante}")
	public Map<String, Double> analisisPorContaminante(@PathVariable String contaminante) {
		return service.analisisPorContaminante(contaminante);
	}
	
	@Operation(summary = "Trae un analisis general de la calidad del aire en la estacion de mochuelo")
	@GetMapping("/analisis")
	public List<ContaminanteDTO> analisis() {
		return service.analisis();
	}
}
