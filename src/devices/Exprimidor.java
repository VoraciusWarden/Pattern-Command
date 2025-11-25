package devices;

public class Exprimidor {
    public void prepararJugo(String tipo) {
        System.out.println("Exprimidor: Preparando jugo"  + tipo);
        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Exprimidor: Jugo '" + tipo + "' listo.");
    }
}
