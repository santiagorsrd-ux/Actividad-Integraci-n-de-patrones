package com.pedidos.model;

import java.util.ArrayList;
import java.util.List;

import com.pedidos.strategy.EstrategiaEnvio;
import com.pedidos.observer.Observador;

public class Pedido {

    protected String estado;
    protected EstrategiaEnvio estrategiaEnvio;
    protected List<Observador> observadores = new ArrayList<>();

    // Cambiar estado del pedido
    public void cambiarEstado(String estado) {
        this.estado = estado;
        notificarObservadores();
    }

    // Cambiar estrategia de envío (Strategy)
    public void setEstrategia(EstrategiaEnvio estrategiaEnvio) {
        this.estrategiaEnvio = estrategiaEnvio;
    }

    // Calcular costo usando la estrategia
    public double calcularCostoEnvio() {
        if (estrategiaEnvio == null) {
            System.out.println("No hay estrategia de envío definida");
            return 0;
        }
        return estrategiaEnvio.calcularCosto();
    }

    // Agregar observadores
    public void agregarObservador(Observador o) {
        observadores.add(o);
    }

    // Notificar observadores (Observer)
    public void notificarObservadores() {
        for (Observador o : observadores) {
            o.actualizar(estado);
        }
    }
}