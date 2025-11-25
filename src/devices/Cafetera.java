package devices;

public class Cafetera {
    public void prepararCafe(String tipo) {
        System.out.println("Barista: Preparando café '" + tipo + "'...");
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Barista: Café '" + tipo + "' listo.");
    }
}
