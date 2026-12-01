package com.calidad_aire.UD.mapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.core.io.ClassPathResource;

import com.calidad_aire.UD.model.Medicion;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class MedicionMapper {

	private static final ObjectMapper objectMapper = new ObjectMapper();
	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	public static List<Medicion> cargar() {
		List<Medicion> mediciones = new ArrayList<>();
		try {
			JsonNode raiz = objectMapper.readTree(new ClassPathResource("datos.json").getInputStream());
			for (JsonNode nodo : raiz) {
				mediciones.add(new Medicion(
						nodo.get("msfl_code").asString(),
						Double.parseDouble(nodo.get("med_concentracion_estandar").asString()),
						LocalDateTime.parse(nodo.get("med_fecha_inicio").asString(), FORMATTER),
						LocalDateTime.parse(nodo.get("med_fecha_final").asString(), FORMATTER)
				));
			}
		} catch (Exception e) {
		}
		return mediciones;
	}
}