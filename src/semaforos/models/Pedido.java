package semaforos.models;

public class Pedido {
    private final int id;
    private final String cliente;
    private final double total;
    
    public Pedido(int id, String cliente, double total) {
        this.id = id;
        this.cliente = cliente;
        this.total = total;
    }
    public int getId() {
        return id;
    }
    public String getCliente() {
        return cliente;
    }
    public double getTotal() {
        return total;
    }

    public void validar() throws InterruptedException{
        System.out.println(this+"-> validar datos");
        //Simular un tiempo de consulta de datos
        Thread.sleep(id+500L);

        System.out.println(this+"-> validando");
    }

    public void facturar() throws InterruptedException{
        System.out.println(this+"-> generando factura");
        //Simular un tiempo de generacion de factura
        Thread.sleep(id+500L);
        
        System.out.println(this+"-> factura generada");
    }
    @Override
    public String toString() {
        return "Pedido "+id+" cliente->"+cliente;
    }
}
