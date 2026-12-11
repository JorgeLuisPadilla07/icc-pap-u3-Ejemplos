package sincronizacion;

public class AppS {
    public static void main(String[] args) throws Exception{
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
    }

    private static void runEjemplo3() throws InterruptedException {
     /**
     * Acceso con sincronizacions pero no a todo el bloque del metodo
     * Solo protege lo necesario
     * 
     * Ambos hilos pueden ejecutar parte del metodo de manera paralela
     * y parte del metodo de manera concurrente.
     */
        System.out.println("\nE3 -> Con sincronizacion especifica");
        //Recurso compartido
        ReservaMonitor reserva = new ReservaMonitor(1);
        HiloReserva hiloReserva1 = new HiloReserva("Juan", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);

        hiloReserva1.start();
        hiloReserva2.start();

        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles: "+reserva.getDisponibles());
    }

    /**
     * Acceso con sincronizacions
     * 
     */
    private static void runEjemplo2() throws InterruptedException {
        System.out.println("\nE2 -> Con sincronizacion");
        //Recurso compartido
        ReservaSincronizada reserva = new ReservaSincronizada(1);
        HiloReserva hiloReserva1 = new HiloReserva("Juan", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);

        hiloReserva1.start();
        hiloReserva2.start();

        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles: "+reserva.getDisponibles());
    }
    /**
     *  Acceso sin sincronizacion
     *  
     */
    private static void runEjemplo1() throws InterruptedException {
        System.out.println("\nE1 -> Sin sincronizacion");
        //Recurso compartido
        Reserva reserva = new Reserva(1);
        HiloReserva hiloReserva1 = new HiloReserva("Juan", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);

        hiloReserva1.start();
        hiloReserva2.start();

        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles: "+reserva.getDisponibles());
    }


}
