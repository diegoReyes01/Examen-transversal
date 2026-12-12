package Trabajo.arriendoaustral.Model;

public class ArriendoAuto extends Arriendo {
    private int cantidadPuertas;
    private String transmision;

    public ArriendoAuto(String codigoArriendo
            , String patente, Cliente cliente
            , int cantidadDias
            , int valorDiario
            , String estado
            , int cantidadPuertas
            , String transmision) {
        //ESTAS SON LAS QUE hereda de la clase padre
        super(codigoArriendo
                , patente
                , cliente
                , cantidadDias
                , valorDiario
                , estado);
        // Validar cantidad de puertas
        if (cantidadPuertas <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de puertas debe ser mayor que cero");
        }
        if (transmision == null ||
                (!transmision.equalsIgnoreCase("Manual") &&
                        !transmision.equalsIgnoreCase("Automatica"))) {

            throw new IllegalArgumentException(
                    "La transmisión debe ser Manual o Automatica");
        }

        this.cantidadPuertas = cantidadPuertas;
        this.transmision = transmision;
    }
    //la implementacion de la interfaz
    // o mejor dicho la sobreescritura de  metodo
    public int calcularTotal() {
        int total = getValorDiario()*getCantidadDias();
        if (transmision.equalsIgnoreCase("Automatica"))
        {
            total = total+(2500*getCantidadDias());
        }
        return total;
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
        if (transmision == null ||
                (!transmision.equalsIgnoreCase("Manual") &&
                        !transmision.equalsIgnoreCase("Automatica"))) {

            throw new IllegalArgumentException(
                    "La transmisión debe ser Manual o Automatica");
        }
        this.transmision = transmision;
    }

}

