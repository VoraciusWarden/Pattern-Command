package waiter;

import kitchen.Kitchen;
import model.Order;

public class Waiter {
    private final Kitchen kitchen;

    public Waiter(Kitchen kitchen) {
        this.kitchen = kitchen;
    }

    public void sendOrder(Order order) {
        System.out.println("Mesero: Enviando pedido " + order);
        kitchen.placeOrder(order);
    }

    public Order createOrder() { return new Order(); }
}
