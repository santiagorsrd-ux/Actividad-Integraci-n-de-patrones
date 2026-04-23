package com.pedidos.singleton;

public class ConfiguracionSistema {

    // Instancia única (Singleton)
    private static ConfiguracionSistema instancia;

    private double impuesto;
    private String moneda;

    // Constructor privado (CLAVE del Singleton)
    private ConfiguracionSistema() {
        impuesto = 0.19;
        moneda = "COP";
    }

    // Método para obtener la única instancia
    public static ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public String getMoneda() {
        return moneda;
    }
}