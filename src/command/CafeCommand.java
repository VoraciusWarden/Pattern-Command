package command;

import devices.Cafetera;

public class CafeCommand implements Command {
    private final Cafetera cafetera;
    private final String tipo;
    private volatile boolean cancelled = false;

    public CafeCommand(Cafetera cafetera, String tipo) {
        this.cafetera = cafetera;
        this.tipo = tipo;
    }

    @Override
    public void execute() {
        if (cancelled) {
            System.out.println("CafeCommand: Cancelado antes de ejecutar: " + tipo);
            return;
        }
        cafetera.prepararCafe(tipo);
    }

    @Override
    public void cancel() {
        cancelled = true;
        System.out.println("CafeCommand: Pedido cancelado: " + tipo);
    }

    @Override
    public String getDescription() {
        return "Café: " + tipo;
    }

    @Override
    public boolean isCancelled() { return cancelled; }
}
