package com.pedidos.decorator;

public class NotificacionLogging extends NotificacionDecorador {

    public NotificacionLogging(Notificacion notificacion) {
        super(notificacion);
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("LOG: Preparando envío...");
        super.enviar(mensaje);
    }
}