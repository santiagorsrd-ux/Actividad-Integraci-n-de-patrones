package com.pedidos.strategy;

public class EnvioProgramado implements EstrategiaEnvio {

    @Override
    public double calcularCosto() {
        return 8000;
    }
}