package com.calidad_aire.UD.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.stereotype.Service;

import com.calidad_aire.UD.dto.ContaminanteDTO;
import com.calidad_aire.UD.exception.ContaminanteNoExisteException;
import com.calidad_aire.UD.mapper.MedicionMapper;
import com.calidad_aire.UD.model.Medicion;

@Service
public class CalidadAireService {
	
	final List<Medicion> mediciones=MedicionMapper.cargar();
	final String[] contaminantes = {"PM2.5", "NO2", "SO2"};

	public List<Medicion> listar(){
		return this.mediciones;
	}
	
	public Map<String, Double> analisisPorContaminante(String contaminante) {
		if(!Arrays.asList(contaminantes).contains(contaminante))
			throw new ContaminanteNoExisteException("No existe ningun contaminante dentro del DataSet con codigo: "+contaminante);
	    List<Double> valores = new ArrayList<>();
	    Map<LocalDate, List<Double>> porDia = new TreeMap<>();
	    Map<String, Double> resultados = new LinkedHashMap<>();
	    boolean esPM25 = contaminante.equalsIgnoreCase("PM2.5");

	    for (Medicion medicion : mediciones) {
	        if (medicion.getContaminante().equalsIgnoreCase(contaminante)) {
	            if (esPM25) {
	                porDia.computeIfAbsent(medicion.getFechaInicio().toLocalDate(),
	                        k -> new ArrayList<>()).add(medicion.getValor());
	            } else {
	                valores.add(medicion.getValor());
	            }
	        }
	    }

	    for (List<Double> delDia : porDia.values()) {
	        if (delDia.size() < 18) {
	            continue; 
	        }
	        double sumaDia = 0;
	        for (double v : delDia) {
	            sumaDia += v;
	        }
	        valores.add(sumaDia / delDia.size());
	    }

	    int n = valores.size();
	    resultados.put("Total de registros", (double) n);
	    if (n == 0) {
	        return resultados;
	    }

	    Collections.sort(valores);

	    double suma = 0;
	    for (double v : valores) {
	        suma += v;
	    }
	    double promedio = suma / n;
	    double minimo = valores.get(0);
	    double maximo = valores.get(n - 1);

	    double mediana;
	    if (n % 2 == 1) {
	        mediana = valores.get(n / 2);
	    } else {
	        mediana = (valores.get(n / 2 - 1) + valores.get(n / 2)) / 2;
	    }

	    resultados.put("Promedio", Math.round(promedio * 100.0) / 100.0);
	    resultados.put("Minimo",   Math.round(minimo * 100.0) / 100.0);
	    resultados.put("Maximo",   Math.round(maximo * 100.0) / 100.0);
	    resultados.put("Mediana",  Math.round(mediana * 100.0) / 100.0);

	    if (n > 1) {
	        double sumaCuadrados = 0;
	        for (double v : valores) {
	            sumaCuadrados += Math.pow(v - promedio, 2);
	        }
	        double desviacion = Math.sqrt(sumaCuadrados / (n - 1));
	        resultados.put("Desviacion estandar", Math.round(desviacion * 100.0) / 100.0);
	    }

	    return resultados;
	}
	
	public List<ContaminanteDTO> analisis() {
	    List<ContaminanteDTO> resultado = new ArrayList<>();

	    for (String contaminante : contaminantes) {
	        ContaminanteDTO dto = new ContaminanteDTO();
	        dto.setNombre(contaminante);
	        
	        Double promedio = analisisPorContaminante(contaminante).get("Promedio");
	        dto.setPromedioAcumulado(promedio);

	        switch (contaminante) {
	            case "NO2":
	                dto.setDescripcion("Dióxido de Nitrógeno: Gas irritante generado por tráfico vehicular y combustión industrial. Evaluado con límite horario de 200 µg/m³ (Res. 2254 de 2017).");
	                dto.setEstado((promedio > 200) ? "Inestable" : "Estable");
	                break;

	            case "SO2":
	                dto.setDescripcion("Dióxido de Azufre: Gas incoloro proveniente de la quema de combustibles fósiles con azufre. Evaluado con límite horario de 100 µg/m³ (Res. 2254 de 2017).");
	                dto.setEstado((promedio > 100) ? "Inestable" : "Estable");
	                break;

	            case "PM2.5":
	                dto.setDescripcion("Material Particulado Fino: Partículas microscópicas por combustión y quemas que penetran los pulmones. Evaluado con límite de 24 horas de 37 µg/m³ (Res. 2254 de 2017).");
	                dto.setEstado((promedio > 37) ? "Inestable" : "Estable");
	                break;
	        }

	        resultado.add(dto);
	    }

	    return resultado;
	}
}
