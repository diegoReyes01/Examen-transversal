package Trabajo.arriendoaustral.Model;

public class Cliente {
    private String codigoCliente;
    private String nombre;

    public Cliente(String codigoCliente, String nombre) {
        if (codigoCliente == null || !codigoCliente.matches("CLI-[0-9]{4}")) {
            throw new IllegalArgumentException("El código debe tener el formato CLI-0001");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        }
        this.codigoCliente = codigoCliente;
        this.nombre = nombre;
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(String codigoCliente) {
        if (codigoCliente == null || !codigoCliente.matches("CLI-[0-9]{4}")) {
            throw new IllegalArgumentException("Formato de código inválido");
        }



        this.codigoCliente = codigoCliente;
    }

    public String getNombre() {
        return nombre;

    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        }

        this.nombre = nombre.trim();
    }
}
