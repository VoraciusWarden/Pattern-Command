package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Representa una orden de pedido en el sistema. 
 * Contiene una lista de OrderItems y un estado.
 */

public class Order {
    public enum OrderStatus { PENDIENTE, PREPARANDO, COMPLETADO, CANCELADO }

    private static final AtomicInteger NEXT_ID = new AtomicInteger(1);
    private final int id;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderStatus status = OrderStatus.PENDIENTE;

    public Order() { this.id = NEXT_ID.getAndIncrement(); }

    public int getId() { return id; }

    /**
     * Añade un ítem a la orden. Solo es posible si la orden está PENDIENTE.
     */

    public synchronized boolean addItem(OrderItem item) {
        if (status != OrderStatus.PENDIENTE) return false;
        items.add(item);
        return true;
    }

    /**
     * Elimina un ítem de la orden por su descripción. Solo es posible si la orden está PENDIENTE.
     */

    public synchronized boolean removeItemByDescription(String description) {
        if (status != OrderStatus.PENDIENTE) return false;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getDescription().equals(description)) {
                items.get(i).cancel();
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public synchronized List<OrderItem> getItems() { return Collections.unmodifiableList(new ArrayList<>(items)); }

    public synchronized OrderStatus getStatus() { return status; }

    /**
     * Establece el nuevo estado de la orden.
     */

    public synchronized void setStatus(OrderStatus status) { this.status = status; }

    /**
     * Cancela la orden y todos sus ítems.
     * Previene la cancelación si la orden ya está completada o cancelada.
     */

    public synchronized void cancelOrder() {
        if (status == OrderStatus.COMPLETADO || status == OrderStatus.CANCELADO) return;
        status = OrderStatus.CANCELADO;
        for (OrderItem it : items) it.cancel();
    }

    @Override
    public String toString() {
        return "Orden #" + id + "[Estado: " + status + ", items=" + items.size() + "]";
    }
}
