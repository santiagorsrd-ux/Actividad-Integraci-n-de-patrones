package com.pedidos.decorator;

public class NotificacionReintento extends NotificacionDecorador {

    public NotificacionReintento(Notificacion notificacion) {
        super(notificacion);
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("Intentando enviar (1)...");
        super.enviar(mensaje);
    }
}