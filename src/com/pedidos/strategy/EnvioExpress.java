package com.pedidos.strategy;

public class EnvioExpress implements EstrategiaEnvio {

    @Override
    public double calcularCosto() {
        return 20000;
    }
}