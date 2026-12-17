package Trabajo.arriendoaustral.Model;

public class ArriendoAuto extends Arriendo {

    private int cantidadPuertas;
    private String transmision;

    public ArriendoAuto(String codigoArriendo, String patente,
                        Cliente cliente, int cantidadDias,
                        int valorDiario, String estado,
                        int cantidadPuertas, String transmision) {

        super(codigoArriendo, patente, cliente, cantidadDias, valorDiario, estado);

        setCantidadPuertas(cantidadPuertas);
        setTransmision(transmision);
    }

    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    public void setCantidadPuertas(int cantidadPuertas) {
        if (cantidadPuertas <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de puertas debe ser mayor que cero");
        }

        this.cantidadPuertas = cantidadPuertas;
    }

    public String getTransmision() {
        return transmision;
    }

    public void setTransmision(String transmision) {
        if (!"Manual".equalsIgnoreCase(transmision) &&
                !"Automatica".equalsIgnoreCase(transmision)) {

            throw new IllegalArgumentException(
                    "La transmisión debe ser Manual o Automatica");
        }

        this.transmision = transmision;
    }

    @Override
    public int calcularTotal() {
        int valorDiario = getValorDiario();

        if ("Automatica".equalsIgnoreCase(transmision)) {
            valorDiario += 2500;
        }

        return valorDiario * getCantidadDias();
    }
}