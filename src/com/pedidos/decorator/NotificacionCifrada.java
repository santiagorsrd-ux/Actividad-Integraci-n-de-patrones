package com.pedidos.decorator;

public class NotificacionCifrada extends NotificacionDecorador {

    public NotificacionCifrada(Notificacion notificacion) {
        super(notificacion);
    }

    @Override
    public void enviar(String mensaje) {
        String cifrado = "***" + mensaje + "***";
        super.enviar(cifrado);
    }
}