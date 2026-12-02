public class HiloIncrementador extends Thread {

    private final ContadorCompartido contador;

    public HiloIncrementador(String nombre, ContadorCompartido c) {
        super(nombre);
        this.contador = c;
    }

    @Override 
    public void run(){
        for (int i = 1; i < 5; i++) {
            contador.incrementar();
            System.out.println(Thread.currentThread().getName() + " Incrementa el contador: " + contador.getValue());
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.err.println(e.getMessage()); 
            }
        }
    }
}
