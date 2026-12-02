public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Inicio: "+ Thread.currentThread().getName());
        //runEjemplo1();
        //runEjemplo2();
        runEjemplo3();
    }
    /**
     * Crear dos hilos (procesos paralelos) que modifiquen un recurso compartido
     * El recurso se crea en main hilo principal
     */
    private static void runEjemplo3() {
        System.out.println("Ejemplo 3");
        ContadorCompartido c = new ContadorCompartido();
        Thread hiloA = new HiloIncrementador("Inc A", c);
        HiloIncrementador hiloB = new HiloIncrementador("Inc B", c);
        hiloA.start();
        hiloB.start();

    }

    private static void runEjemplo2() {
        System.out.println("Ejemplo 2");
        // Creamos un nuevo hilo
        HiloProceso procesoA = new HiloProceso("Proceso A");
        HiloProceso procesoB = new HiloProceso("Proceso B");
        procesoA.start(); // Iniciamos el hilo
        procesoB.run(); // Iniciamos el hilo
        System.out.println("Continua el hilo principal");
    }

    private static void runEjemplo1() {
        System.out.println("Ejemplo 1");
        // Creamos un nuevo hilo
        HiloProceso proceso = new HiloProceso("Proceso A");
        proceso.start(); // Iniciamos el hilo
        System.out.println("Continua el hilo principal");
    }
}
