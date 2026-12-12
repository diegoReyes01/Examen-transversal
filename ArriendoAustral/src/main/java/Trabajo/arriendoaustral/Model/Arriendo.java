package Trabajo.arriendoaustral.Model;

public  abstract class Arriendo implements Cotizable{
    private final String codigoArriendo;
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

    public String getCodigoArriendo() {
        return codigoArriendo;
    }



    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getCantidadDias() {
        return cantidadDias;
    }

    public void setCantidadDias(int cantidadDias) {
        this.cantidadDias = cantidadDias;
    }

    public int getValorDiario() {
        return valorDiario;
    }

    public void setValorDiario(int valorDiario) {
        this.valorDiario = valorDiario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }


}
