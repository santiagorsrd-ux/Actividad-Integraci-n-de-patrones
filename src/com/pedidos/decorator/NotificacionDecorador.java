package com.pedidos.decorator;

public abstract class NotificacionDecorador implements Notificacion {

    protected Notificacion wrappee;

    public NotificacionDecorador(Notificacion notificacion) {
        this.wrappee = notificacion;
    }

    @Override
    public void enviar(String mensaje) {
        wrappee.enviar(mensaje);
    }
}