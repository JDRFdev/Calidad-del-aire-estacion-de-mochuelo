package com.calidad_aire.UD.Configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.info.Info;

import io.swagger.v3.oas.models.OpenAPI;

@Configuration
public class OpenApiConfig {
	@Bean
	public OpenAPI constomOpenApi() {
		return new OpenAPI()
				.info(new Info().title("Calidad del aire estacion de Mochuelo")
				.description("Api para consultar datos estadisticos en relacion a la calidad del aire en la estacion de Mochuelo ubicada en la localidad de Ciudad Bolivar en Bogota D.C")
				.version("v0.0.1"));
				
				
	}
}
