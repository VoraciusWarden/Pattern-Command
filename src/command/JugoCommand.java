package command;

import devices.Exprimidor;

public class JugoCommand implements Command {
    private final Exprimidor exprimidor;
    private final String tipo;
    private volatile boolean cancelled = false;

    public JugoCommand(Exprimidor exprimidor, String tipo) {
        this.exprimidor = exprimidor;
        this.tipo = tipo;
    }

    @Override
    public void execute() {
        if (cancelled) {
            System.out.println("JugoCommand: Cancelado antes de ejecutar: " + tipo);
            return;
        }
        exprimidor.prepararJugo(tipo);
    }

    @Override
    public void cancel() {
        cancelled = true;
        System.out.println("JugoCommand: Pedido cancelado: " + tipo);
    }

    @Override
    public String getDescription() {
        return "Jugo: " + tipo;
    }

    @Override
    public boolean isCancelled() { return cancelled; }
}
