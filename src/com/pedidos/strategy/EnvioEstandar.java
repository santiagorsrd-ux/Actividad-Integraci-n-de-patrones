package com.pedidos.strategy;

public class EnvioEstandar implements EstrategiaEnvio {

    @Override
    public double calcularCosto() {
        return 10000;
    }
}