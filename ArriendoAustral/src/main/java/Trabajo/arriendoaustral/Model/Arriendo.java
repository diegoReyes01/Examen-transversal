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


        // Validar formato del código
        if (codigoArriendo == null ||
                !codigoArriendo.matches("ARR-[0-9]{4}")) {
            throw new IllegalArgumentException(
                    "El código debe tener el formato ARR-0001");
        }

        // Validar estado inicial
        if (estado == null ||
                !estado.equalsIgnoreCase("Reservado")) {
            throw new IllegalArgumentException(
                    "El estado inicial debe ser Reservado");
        }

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
