package Trabajo.arriendoaustral.Model;

public class ArriendoCamioneta extends Arriendo{
    private String traccion;
    private int capacidadCarga;

    public ArriendoCamioneta(String codigoArriendo
            , String patente
            , Cliente cliente
            , int cantidadDias
            , int valorDiario
            , String estado
            , String traccion
            , int capacidadCarga) {
                // son las que hereda de la clase padre
        super(codigoArriendo
                , patente
                , cliente
                , cantidadDias
                , valorDiario
                , estado);

        if (traccion == null || traccion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La tracción es obligatoria");
        }

        if (capacidadCarga <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad de carga debe ser mayor que cero");
        }

        this.traccion = traccion;
        this.capacidadCarga = capacidadCarga;
    }

        //implementacion de metodo
        // aparecera rojo porque aun no se crean los getter y setter de la clase padre
    @Override
    public int calcularTotal() {
        int total= getValorDiario()*getCantidadDias();
        total = total+(capacidadCarga*5);
        if (traccion.equalsIgnoreCase("Doble"))
        {
            total=total+(4000*getCantidadDias());
        }
        return total;
    }

    public String getTraccion() {
        return traccion;
    }

    public void setTraccion(String traccion) {
        if (traccion == null || traccion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La tracción es obligatoria");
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
}
