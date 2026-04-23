package com.pedidos.observer;

public class Logistica implements Observador {

    @Override
    public void actualizar(String estado) {
        System.out.println("Logística notificada: el pedido está en estado -> " + estado);
    }
}