package com.pedidos.factory;

import com.pedidos.model.Pedido;
import com.pedidos.model.PedidoNacional;
import com.pedidos.model.PedidoInternacional;

public class FabricaPedido {

    public static Pedido crearPedido(String tipo) {

        if (tipo.equalsIgnoreCase("nacional")) {
            return new PedidoNacional();
        } else if (tipo.equalsIgnoreCase("internacional")) {
            return new PedidoInternacional();
        }

        System.out.println("Tipo de pedido no válido");
        return null;
    }
}