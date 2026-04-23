package com.pedidos.observer;

public class Cliente implements Observador {

    @Override
    public void actualizar(String estado) {
        System.out.println("Cliente notificado: el pedido está en estado -> " + estado);
    }
}