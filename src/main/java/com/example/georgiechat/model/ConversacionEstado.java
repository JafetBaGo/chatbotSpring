package com.example.georgiechat.model;

import java.util.HashMap;
import java.util.Map;

public class ConversacionEstado {
    private String flujo; // "lubricantes", "filtros", "bandas", "anticongelantes_ligero", etc.
    private int paso; // 0, 1, 2, 3...
    private Map<String, String> datos;

    public ConversacionEstado() {
        this.datos = new HashMap<>();
        this.paso = 0;
    }

    public String getFlujo() {
        return flujo;
    }

    public void setFlujo(String flujo) {
        this.flujo = flujo;
    }

    public int getPaso() {
        return paso;
    }

    public void setPaso(int paso) {
        this.paso = paso;
    }

    public void incrementarPaso() {
        this.paso++;
    }

    public Map<String, String> getDatos() {
        return datos;
    }

    public void guardarDato(String clave, String valor) {
        this.datos.put(clave, valor);
    }

    public void reset() {
        this.flujo = null;
        this.paso = 0;
        this.datos.clear();
    }
}
