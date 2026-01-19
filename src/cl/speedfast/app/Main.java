package cl.speedfast.app;

import cl.speedfast.model.Pedido;
import cl.speedfast.model.PedidoComida;
import cl.speedfast.model.PedidoEncomienda;
import cl.speedfast.model.PedidoExpress;

public class Main {

    public static void main(String[] args) {

        //Se crea la instancia de los objetos
        Pedido pedido1 = new PedidoComida(1,"Avenida Evergreen 742, Springfield", 100.5);
        Pedido pedido2 = new PedidoEncomienda(2,"Avenida Principal 123, Santiago", 50.0);
        Pedido pedido3 = new PedidoExpress(3,"Avenida Valparaiso 1001, Villa Alemana", 60.9);


        System.out.println("=== RESUMEN DE PEDIDOS ===\n");
        // Mostrar resumen y cálculos
        pedido1.MostrarResumen();
        pedido2.MostrarResumen();
        pedido3.MostrarResumen();

        //Se muestran los tiempos de entrega
        System.out.println("=== TIEMPOS ESTIMADOS DE ENTREGA ===\n");

        // Mostramos solo los tiempos de forma clara y comparativa
        System.out.println("Pedido Comida (ID: " + pedido1.getIdPedido() + "): "
                + pedido1.calcularTiempoEntrega() + " min.");

        System.out.println("Pedido Encomienda (ID: " + pedido2.getIdPedido() + "): "
                + pedido2.calcularTiempoEntrega() + " min.");

        System.out.println("Pedido Express (ID: " + pedido3.getIdPedido() + "): "
                + pedido3.calcularTiempoEntrega() + " min.");

        System.out.println("------------------------------------\n");


        //Se llama al metodo asignarRepartidor() segun el tipo de pedido
        pedido1.asignarRepartidor("Juan Perez");
        System.out.println();

        pedido2.asignarRepartidor("Camila Soto");
        System.out.println();

        pedido3.asignarRepartidor("Luis Díaz");
        System.out.println();
    }
}
