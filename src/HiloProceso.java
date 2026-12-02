// Al extender de Thread, puede se un nuevo proceso (hilo)
// para ello debemos sobreescribir el método run()
public class HiloProceso extends Thread {
    private String nombre;

    public HiloProceso(String nombre) {
        //super(nombre);
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(nombre + " Mensaje: " + (i + " Ejecutando en: " + Thread.currentThread().getName()));
        }
        try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.err.println(e.getMessage()); 
            }
        }
}
