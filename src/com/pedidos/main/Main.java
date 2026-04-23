package com.pedidos.main;

import com.pedidos.factory.FabricaPedido;
import com.pedidos.model.Pedido;
import com.pedidos.observer.Cliente;
import com.pedidos.observer.Logistica;
import com.pedidos.strategy.EnvioEstandar;
import com.pedidos.strategy.EnvioExpress;
import com.pedidos.decorator.*;
import com.pedidos.singleton.ConfiguracionSistema;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== INICIO DEL SISTEMA =====\n");

        //  SINGLETON
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        System.out.println("CONFIGURACIÓN GLOBAL:");
        System.out.println("Moneda: " + config.getMoneda());
        System.out.println("Impuesto: " + config.getImpuesto());
        System.out.println("--------------------------------\n");

        //  FACTORY
        System.out.println("CREANDO PEDIDO...");
        Pedido pedido = FabricaPedido.crearPedido("nacional");
        System.out.println("--------------------------------\n");

        //  OBSERVER
        System.out.println("AGREGANDO OBSERVADORES...");
        pedido.agregarObservador(new Cliente());
        pedido.agregarObservador(new Logistica());
        System.out.println("--------------------------------\n");

        //  STRATEGY
        System.out.println("ESTRATEGIA DE ENVÍO INICIAL:");
        pedido.setEstrategia(new EnvioEstandar());
        System.out.println("Costo envío: " + pedido.calcularCostoEnvio());

        System.out.println("\nCAMBIANDO A ENVÍO EXPRESS...");
        pedido.setEstrategia(new EnvioExpress());
        System.out.println("Nuevo costo envío: " + pedido.calcularCostoEnvio());
        System.out.println("--------------------------------\n");

        //  CAMBIO DE ESTADO (OBSERVER)
        System.out.println("CAMBIANDO ESTADOS DEL PEDIDO...");
        pedido.cambiarEstado("EN PREPARACION");
        pedido.cambiarEstado("ENVIADO");
        System.out.println("--------------------------------\n");

        //  DECORATOR
        System.out.println("ENVIANDO NOTIFICACIÓN CON DECORADORES...");
        Notificacion notificacion = new NotificacionLogging(
                                        new NotificacionCifrada(
                                            new NotificacionBase()));

        notificacion.enviar("Pedido enviado correctamente");

        System.out.println("\n===== FIN DEL SISTEMA =====");
    }
}