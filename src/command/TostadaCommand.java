package command;

import devices.Tostadora;

public class TostadaCommand implements Command {
    private final Tostadora tostadora;
    private final String tipo;
    private volatile boolean cancelled = false;

    public TostadaCommand(Tostadora tostadora, String tipo) {
        this.tostadora = tostadora;
        this.tipo = tipo;
    }

    @Override
    public void execute() {
        if (cancelled) {
            System.out.println("TostadaCommand: Cancelado antes de ejecutar: " + tipo);
            return;
        }
        tostadora.prepararTostada(tipo);
    }

    @Override
    public void cancel() {
        cancelled = true;
        System.out.println("TostadaCommand: Pedido cancelado: " + tipo);
    }

    @Override
    public String getDescription() {
        return "Tostada: " + tipo;
    }

    @Override
    public boolean isCancelled() { return cancelled; }
}
