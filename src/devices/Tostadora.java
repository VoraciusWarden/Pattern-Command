package devices;

public class Tostadora {
    public void prepararTostada(String tipo) {
        System.out.println("Tostadora: Preparando tostada '" + tipo + "'...");
        try {
            Thread.sleep(600);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Tostadora: Tostada '" + tipo + "' lista.");
    }
}
