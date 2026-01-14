package com.aluracursos.LiterAlura.service.api;

import com.aluracursos.LiterAlura.modelo.Libro;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvierteDatos implements IConvierteDatos {
    private ObjectMapper objectMapper = new ObjectMapper();


    @Override
    public <T> T obtenerDatos(String json, Class<T> clase) {
        if (json == null || json.isBlank()){
            throw new RuntimeException("El json esta vacío");
        }

        try {
            return objectMapper.readValue(json,clase);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error al convertir json a " + clase.getSimpleName(), e);
        }
    }
}
