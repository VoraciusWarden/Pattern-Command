package kitchen;

import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import model.Order;
import model.OrderItem;

/**
 * La clase Cocina implementa el patrón Singleton y gestiona el procesamiento de órdenes en un hilo de trabajo separado.
 * Actúa como el 'Invoker' en el patrón Command y maneja la concurrencia de la cola de pedidos.
 */

public class Kitchen {
    private static final Kitchen INSTANCE = new Kitchen();

    private final BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
    private final Map<Integer, Order> orders = new ConcurrentHashMap<>();

    /**
     * Constructor privado para implementar el patrón Singleton.
     * Inicia el hilo 'cociner@' para procesar órdenes.
     */

    private Kitchen() {
        Thread worker = new Thread(this::processLoop, "cociner@");
        worker.setDaemon(true);
        worker.start();
    }

    public static Kitchen getInstance() { return INSTANCE; }

    public void placeOrder(Order order) {
        orders.put(order.getId(), order);
        System.out.println("Cociner@: Pedido recibido " + order);
        queue.add(order);
    }

    /**
     * Intenta cancelar una orden por su ID. Solo se permite si la orden está PENDIENTE.
     */

    public boolean cancelOrder(int orderId) {
        Order order = orders.get(orderId);
        if (order == null) return false;
        synchronized (order) {
            if (order.getStatus() != Order.OrderStatus.PENDIENTE) {
                System.out.println("Cociner@: No se puede cancelar, ya está en preparación o completado: " + order);
                return false;
            }
            order.cancelOrder();
            queue.remove(order);
            System.out.println("Cociner@: Pedido cancelado " + order);
            return true;
        }
    }

    /**
     * Intenta añadir un ítem a una orden. Solo se permite si la orden está PENDIENTE.
     */

    public boolean addItemToOrder(int orderId, OrderItem item) {
        Order order = orders.get(orderId);
        if (order == null) return false;
        synchronized (order) {
            boolean ok = order.addItem(item);
            if (ok) System.out.println("Cociner@: Item añadido a " + order + " -> " + item.getDescription());
            return ok;
        }
    }

    /**
     * Intenta eliminar un ítem de una orden por su descripción. Solo se permite si la orden está PENDIENTE.
     */

    public boolean removeItemFromOrder(int orderId, String description) {
        Order order = orders.get(orderId);
        if (order == null) return false;
        synchronized (order) {
            boolean ok = order.removeItemByDescription(description);
            if (ok) System.out.println("Cociner@: Item eliminado de " + order + " -> " + description);
            return ok;
        }
    }

    /**
     * El bucle principal de procesamiento del cocinero.
     * Toma órdenes de la cola y ejecuta los comandos de los ítems.
     */

    private void processLoop() {
        while (true) {
            try {
                Order order = queue.take();
                synchronized (order) {
                    if (order.getStatus() != Order.OrderStatus.PENDIENTE) continue;
                    order.setStatus(Order.OrderStatus.PREPARANDO);
                }
                System.out.println("Cocinero@: Procesando orden " + order);
                for (OrderItem item : order.getItems()) {
                    synchronized (item) {
                        if (item.getStatus() == OrderItem.ItemStatus.CANCELLED) continue;
                        item.setStatus(OrderItem.ItemStatus.PREPARING);
                    }
                    item.getCommand().execute();
                    item.setStatus(OrderItem.ItemStatus.COMPLETED); // Transición a COMPLETED
                }
                synchronized (order) {
                    if (order.getStatus() != Order.OrderStatus.CANCELADO) order.setStatus(Order.OrderStatus.COMPLETADO); // Marcar orden como COMPLETADO si no fue CANCELADO
                }
                System.out.println("Cociner@: Pedido completado " + order);
                orders.remove(order.getId());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
