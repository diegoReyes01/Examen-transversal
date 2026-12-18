package Trabajo.arriendoaustral.Model;

public class ArriendoCamioneta extends Arriendo {

    private String traccion;
    private int capacidadCarga;

    public ArriendoCamioneta(String codigoArriendo, String patente,
                             Cliente cliente, int cantidadDias,
                             int valorDiario, String estado,
                             String traccion, int capacidadCarga) {

        super(codigoArriendo, patente, cliente, cantidadDias, valorDiario, estado);

        setTraccion(traccion);
        setCapacidadCarga(capacidadCarga);
    }

    public String getTraccion() {
        return traccion;
    }

    public void setTraccion(String traccion) {
        if (traccion == null || traccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La tracción es obligatoria");
        }

        this.traccion = traccion;
    }

    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(int capacidadCarga) {
        if (capacidadCarga <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad de carga debe ser mayor que cero");
        }

        this.capacidadCarga = capacidadCarga;
    }


        // sobre escritura de metodos
    // recibe su propia implementacion definido a partir de la interfaz
    @Override
    public int calcularTotal() {
        int valorDiario = getValorDiario();

        if ("4x4".equalsIgnoreCase(traccion) ||
                "Doble".equalsIgnoreCase(traccion)) {
            valorDiario += 4000;
        }

        return valorDiario * getCantidadDias() + capacidadCarga * 5;
    }
}