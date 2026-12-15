package Trabajo.arriendoaustral.Model;

import java.util.ArrayList;

public class GestionArriendos {
    private ArrayList<Arriendo> arriendos;
    private ArrayList<Cliente> clientes;

    public GestionArriendos(){
        arriendos = new ArrayList<>();
        clientes = new ArrayList<>();
    }
    public void agregarCliente(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }

        for (Cliente clienteRegistrado : clientes) {

            if (clienteRegistrado.getCodigoCliente().equals(cliente.getCodigoCliente())) {
                throw new IllegalArgumentException("El código de cliente ya está registrado");
            }
        }

        clientes.add(cliente);
    }

    // Buscar cliente
    public Cliente buscarCliente(String codigoCliente) {

        for (Cliente cliente : clientes) {

            if (cliente.getCodigoCliente().equals(codigoCliente)) {
                return cliente;
            }
        }

        return null;
    }
    // Implementamos el metodo agregar arriendo
    public void agregarArriendo(Arriendo arriendo) {
        // 1. Comprobar que el arriendo no sea nulo
        if (arriendo == null) {
            throw new IllegalArgumentException(
                    "El arriendo no puede estar vacío"
            );
        }
        // 2. Validar cliente
        if (arriendo.getCliente() == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un cliente");
        }

        // 3. Validar patente
        if (arriendo.getPatente() == null ||
                arriendo.getPatente().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La patente es obligatoria");
        }

        // 4. Validar cantidad de días
        if (arriendo.getCantidadDias() <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de días debe ser mayor que cero");
        }

        // 5. Validar valor diario
        if (arriendo.getValorDiario() <= 0) {
            throw new IllegalArgumentException(
                    "El valor diario debe ser mayor que cero");
        }

        // 6. Validar estado
        if (arriendo.getEstado() == null ||
                arriendo.getEstado().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El estado del arriendo es obligatorio");
        }

        // 7. Comprobar códigos de arriendo repetidos
        for (Arriendo arriendoRegistrado : arriendos) {

            if (arriendoRegistrado.getCodigoArriendo()
                    .equals(arriendo.getCodigoArriendo())) {

                throw new IllegalArgumentException(
                        "El código de arriendo ya está registrado");
            }
        }

        // 8. Crear contador de arriendos
        int contador = 0;

        // 9. Recorrer todos los arriendos registrados
        for (Arriendo arriendoRegistrado : arriendos) {

            // Comparar códigos de clientes
            if (arriendoRegistrado.getCliente() != null &&
                    arriendoRegistrado.getCliente().getCodigoCliente()
                            .equals(arriendo.getCliente().getCodigoCliente())) {

                contador++;
            }
        }

        // 10. Validar requisito R2: máximo 5 arriendos
        if (contador >= 5) {

            throw new IllegalArgumentException(
                    "El cliente ya tiene el máximo de 5 arriendos");
        }

        // 11. Agregar arriendo al ArrayList
        arriendos.add(arriendo);

    }

    // Implementamos el metodo actualizar arriendo
    public void actualizarArriendo(Arriendo arriendoActualizado) {
        if (arriendoActualizado == null) {
            throw new IllegalArgumentException("El arriendo no puede estar vacío");
        }

        if (arriendoActualizado.getCliente() == null) {
            throw new IllegalArgumentException("Debe seleccionar un cliente");
        }

        if (arriendoActualizado.getPatente() == null ||
                arriendoActualizado.getPatente().trim().isEmpty()) {
            throw new IllegalArgumentException("La patente es obligatoria");
        }

        if (arriendoActualizado.getCantidadDias() <= 0) {
            throw new IllegalArgumentException("La cantidad de días debe ser mayor que cero");
        }

        if (arriendoActualizado.getValorDiario() <= 0) {
            throw new IllegalArgumentException("El valor diario debe ser mayor que cero");
        }

        if (arriendoActualizado.getEstado() == null ||
                arriendoActualizado.getEstado().trim().isEmpty()) {
            throw new IllegalArgumentException("El estado del arriendo es obligatorio");
        }

        int indice = -1;
        for (int i = 0; i < arriendos.size(); i++) {
            if (arriendos.get(i).getCodigoArriendo()
                    .equals(arriendoActualizado.getCodigoArriendo())) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            throw new IllegalArgumentException("El arriendo a actualizar no existe");
        }

        // Validar requisito R2: máximo 5 arriendos por cliente (sin contar el mismo arriendo)
        int contador = 0;
        for (Arriendo arriendoRegistrado : arriendos) {
            if (!arriendoRegistrado.getCodigoArriendo().equals(arriendoActualizado.getCodigoArriendo()) &&
                    arriendoRegistrado.getCliente() != null &&
                    arriendoRegistrado.getCliente().getCodigoCliente()
                            .equals(arriendoActualizado.getCliente().getCodigoCliente())) {
                contador++;
            }
        }

        if (contador >= 5) {
            throw new IllegalArgumentException("El cliente ya tiene el máximo de 5 arriendos");
        }

        arriendos.set(indice, arriendoActualizado);
    }

    // Implementamos el metodo eliminar arriendo
    public void eliminarArriendo(String codigoArriendo) {
        if (codigoArriendo == null || codigoArriendo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de arriendo es obligatorio");
        }

        for (int i = 0; i < arriendos.size(); i++) {
            if (arriendos.get(i).getCodigoArriendo().equals(codigoArriendo)) {
                arriendos.remove(i);
                return;
            }
        }

        throw new IllegalArgumentException("Arriendo no encontrado");
    }

    // Implementamos el metodo listar arriendos
    public ArrayList<Arriendo> listarArriendos() {
        return new ArrayList<>(arriendos);
    }

    // Implementamos el metodo buscar arriendo
    public Arriendo buscarArriendo(String codigoArriendo) {

        for (Arriendo arriendo : arriendos) {
            // Aparece en rojo porque falta crear el getter y setter una vez creado desaparece el error
            if (arriendo.getCodigoArriendo().equals(codigoArriendo)) {
                return arriendo;
            }
        }
        return null;
    }
}
