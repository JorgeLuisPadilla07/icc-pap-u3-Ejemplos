package sincronizacion;

public class HiloReserva extends Thread{
    private final Reserva reserva;

    //La dependencia del recurso copartido
    public HiloReserva(String nombre, Reserva reserva){
        super(nombre);
        this.reserva = reserva;
    }

    @Override
    public void run(){
        // todos los hilos utilizan el mismo recurso compartido
        boolean resultado = reserva.reservar();
        System.out.println(getName()+" --> Resultado "+(resultado?" completado ": "sin completar"));
    }
}
