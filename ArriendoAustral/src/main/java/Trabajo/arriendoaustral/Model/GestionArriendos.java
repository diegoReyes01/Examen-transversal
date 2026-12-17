package Trabajo.arriendoaustral.Model;

import java.util.List;

public class GestionArriendos {

    private static final int MAX_CLIENTE = 5;
    private static final int MAX_POR_TIPO = 30;

    public void validarCliente(Cliente cliente) {
        if (cliente == null || cliente.getNombre() == null || cliente.getNombre().isBlank()) {
            throw new IllegalArgumentException("Ingrese el nombre del cliente.");
        }
        if (cliente.getCodigoCliente() == null || !cliente.getCodigoCliente().matches("CLI-[0-9]{4}")) {
            throw new IllegalArgumentException("Código de cliente inválido.");
        }
    }

    public void validarArriendo(Arriendo arriendo) {
        if (arriendo == null) throw new IllegalArgumentException("Seleccione un arriendo.");
        validarCliente(arriendo.getCliente());

        if (arriendo.getCodigoArriendo() == null || !arriendo.getCodigoArriendo().matches("ARR-[0-9]{4}")) {
            throw new IllegalArgumentException("Código de arriendo inválido.");
        }
        if (arriendo.getPatente() == null || arriendo.getPatente().isBlank()) {
            throw new IllegalArgumentException("Ingrese la patente.");
        }
        if (arriendo.getCantidadDias() < 1 || arriendo.getCantidadDias() > 90) {
            throw new IllegalArgumentException("Ingrese entre 1 y 90 días.");
        }
        if (arriendo.getValorDiario() < 1000 || arriendo.getValorDiario() > 1000000) {
            throw new IllegalArgumentException("El valor diario debe estar entre 1.000 y 1.000.000.");
        }
        if (!"Reservado".equals(arriendo.getEstado()) && !"En curso".equals(arriendo.getEstado())
                && !"Devuelto".equals(arriendo.getEstado())) {
            throw new IllegalArgumentException("Estado de arriendo inválido.");
        }
        if (arriendo instanceof ArriendoAuto) {
            ArriendoAuto auto = (ArriendoAuto) arriendo;
            if (auto.getCantidadPuertas() < 2 || auto.getCantidadPuertas() > 5) {
                throw new IllegalArgumentException("Ingrese entre 2 y 5 puertas.");
            }
            if (auto.getTransmision() == null || auto.getTransmision().isBlank()) {
                throw new IllegalArgumentException("Seleccione la transmisión.");
            }
        } else if (arriendo instanceof ArriendoCamioneta) {
            ArriendoCamioneta camioneta = (ArriendoCamioneta) arriendo;
            if (camioneta.getCapacidadCarga() < 100 || camioneta.getCapacidadCarga() > 3500) {
                throw new IllegalArgumentException("Ingrese una carga entre 100 y 3500 kg.");
            }
            if (camioneta.getTraccion() == null || camioneta.getTraccion().isBlank()) {
                throw new IllegalArgumentException("Seleccione la tracción.");
            }
        }
    }

    public String obtenerTipo(Arriendo arriendo) {
        if (arriendo instanceof ArriendoAuto) return "Auto";
        if (arriendo instanceof ArriendoCamioneta) return "Camioneta";
        throw new IllegalArgumentException("Tipo de vehículo inválido.");
    }

    public void validarGuardado(Arriendo nuevo, Arriendo enEdicion, List<Arriendo> registros) {
        int delCliente = 0;
        int activos = 0;
        boolean existe = false;
        String cliente = nuevo.getCliente().getCodigoCliente();
        String tipo = obtenerTipo(nuevo);

        for (Arriendo actual : registros) {
            if (actual.getCodigoArriendo().equals(nuevo.getCodigoArriendo())) {
                existe = true;
                if (enEdicion == null) {
                    throw new IllegalArgumentException("El código de arriendo ya existe.");
                }
                if (!actual.getEstado().equals(enEdicion.getEstado())) {
                    throw new IllegalArgumentException("El estado cambió. Recargue los datos.");
                }
            } else {
                // Al modificar, se excluye el propio arriendo de ambos conteos.
                if (actual.getCliente().getCodigoCliente().equals(cliente)) delCliente++;
                if (!"Devuelto".equals(actual.getEstado()) && obtenerTipo(actual).equals(tipo)) {
                    activos++;
                }
            }
        }

        if (enEdicion != null && !existe) {
            throw new IllegalArgumentException("El arriendo ya no existe.");
        }
        if (delCliente >= MAX_CLIENTE) {
            throw new IllegalArgumentException("El cliente ya tiene 5 arriendos registrados.");
        }
        if (!"Devuelto".equals(nuevo.getEstado()) && activos >= MAX_POR_TIPO) {
            throw new IllegalArgumentException("Ya hay 30 arriendos activos de este tipo.");
        }
    }

    public void avanzarEstado(Arriendo a) {
        if (a == null) throw new IllegalArgumentException("Arriendo no encontrado.");
        if ("Reservado".equals(a.getEstado())) {
            a.setEstado("En curso");
        } else if ("En curso".equals(a.getEstado())) {
            a.setEstado("Devuelto");
        } else {
            throw new IllegalArgumentException("No se puede avanzar el estado.");
        }
    }

    public void validarClienteNuevo(Cliente registrado) {
        if (registrado != null) {
            throw new IllegalArgumentException("Código de cliente registrado. Seleccione el cliente existente.");
        }
    }
}
