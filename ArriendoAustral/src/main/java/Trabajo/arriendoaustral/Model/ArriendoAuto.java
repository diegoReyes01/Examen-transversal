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
        this.cantidadPuertas = cantidadPuertas;
        this.transmision = transmision;
    }



    //esto va debajo de getter  y los setter
    //la implementacion de la interfaz
    // o mejor dicho la sobreescritura de  metodo


    @Override
        // brandon si vez que aparece rojo es porque aun no se crean los constructores de la clase padre
        //
    public int calcularTotal() {
        int total = getValorDiario()*getCantidadDias();
        if (transmision.equalsIgnoreCase("Automatica"))
        {
            total = total+(2500*getCantidadDias());
        }
        return total;
    }
}
