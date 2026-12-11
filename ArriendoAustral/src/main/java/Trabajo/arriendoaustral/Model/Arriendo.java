package Trabajo.arriendoaustral.Model;

public  abstract class Arriendo implements Cotizable{
    private String codigoArriendo;
    private String patente;
    private Cliente cliente;
    private int cantidadDias;
    private int valorDiario;
    private String estado;

    public Arriendo(String codigoArriendo, String patente, Cliente cliente, int cantidadDias, int valorDiario, String estado) {
        this.codigoArriendo = codigoArriendo;
        this.patente = patente;
        this.cliente = cliente;
        this.cantidadDias = cantidadDias;
        this.valorDiario = valorDiario;
        this.estado = estado;
    }

}
