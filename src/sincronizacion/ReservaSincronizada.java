package sincronizacion;

public class ReservaSincronizada extends Reserva{
    public ReservaSincronizada (int disponibilidad){
        super(disponibilidad);
    }

    public synchronized boolean reservar(){
        // El hilo adquiere automaticamente el monitor this
        // Ningun otro puede adquirirlo mientras el primero lo usa
        // es decir mientras este metodo este en ejecucion
        // se logra adicionando syncronized al metodo
        return super.reservar();
    }
}
