package app;

import command.*;
import devices.*;
import kitchen.Kitchen;
import model.*;
import waiter.Waiter;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Kitchen cocina = Kitchen.getInstance();
        Waiter waiter = new Waiter(cocina);

        // Receptores
        Cafetera cafetera = new Cafetera();
        Tostadora tostadora = new Tostadora();
        Exprimidor exprimidor = new Exprimidor();

        // Meseros (crean órdenes y las envían a la cocina):
        // Mesero 1 
        Order order1 = waiter.createOrder();
        order1.addItem(new OrderItem(new CafeCommand(cafetera, "Americano"), "Café Americano"));
        order1.addItem(new OrderItem(new JugoCommand(exprimidor, "Naranja"), "Jugo de naranja"));
        waiter.sendOrder(order1);

        // Mesero 2
        Order order2 = waiter.createOrder();
        order2.addItem(new OrderItem(new TostadaCommand(tostadora, "Integral"), "Tostada integral"));
        waiter.sendOrder(order2);

        // Modificar orden 1 antes de que se prepare (si alcanza a estar en PENDING)
        Thread.sleep(200);
        boolean added = cocina.addItemToOrder(order1.getId(), new OrderItem(new CafeCommand(cafetera, "Latte"), "Café Latte"));
        if (added) System.out.println("Pedido modificado: Se ha añadido Café Latte a " + order1);

        // Cancelar orden 2 antes de preparar
        Thread.sleep(100);
        boolean cancelled = cocina.cancelOrder(order2.getId());
        if (cancelled) System.out.println("Pedido " + order2.getId() + " cancelado por el mesero.");

        // Intentar eliminar un item de la orden 1
        Thread.sleep(100);
        boolean removed = cocina.removeItemFromOrder(order1.getId(), "Jugo de naranja");
        if (removed) System.out.println("Pedido modificado: Jugo eliminado de " + order1);

        // Dar tiempo a la cocina para procesar
        Thread.sleep(5000);
        System.out.println("Pedidos recibidos han sido procesados y entregados.");
    }
}
