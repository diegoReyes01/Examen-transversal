package Trabajo.arriendoaustral.prueba.opp;

import Trabajo.arriendoaustral.Model.*;
import Trabajo.arriendoaustral.dao.ArriendoDAO;
import Trabajo.arriendoaustral.dao.ArriendoDAOMySQL;
import Trabajo.arriendoaustral.dao.ArriendoDAOMySQL;
import Trabajo.arriendoaustral.dao.ClienteDaoMySQL;

public class PruebaArriendo {

    public static void main(String[] args) {

        ArriendoDAOMySQL dao = new ArriendoDAOMySQL();
        ClienteDaoMySQL clienteDAO = new ClienteDaoMySQL();
        GestionArriendos gestion = new GestionArriendos();

        // Comprobar códigos de prueba
        if (clienteDAO.buscarCliente("CLI-9999") != null ||
                dao.buscarArriendo("ARR-9999") != null ||
                dao.buscarArriendo("ARR-9998") != null) {

            System.out.println("Los códigos de prueba no están disponibles");
            return;
        }

        // Crear cliente
        Cliente cliente = new Cliente("CLI-9999", "Diego");

        // Crear auto
        ArriendoAuto auto = new ArriendoAuto(
                "ARR-9999",
                "ABCD12",
                cliente,
                3,
                30000,
                "Reservado",
                4,
                "Automatica"
        );

        // Crear camioneta
        ArriendoCamioneta camioneta = new ArriendoCamioneta(
                "ARR-9998",
                "EFGH34",
                cliente,
                2,
                40000,
                "Reservado",
                "Doble",
                1000
        );

        // Validar datos
        gestion.validarArriendo(auto);
        gestion.validarArriendo(camioneta);

        // Agregar cliente
        clienteDAO.agregarCliente(cliente);

        // Agregar arriendos
        dao.agregarArriendo(auto);
        dao.agregarArriendo(camioneta);

        System.out.println("Arriendos agregados correctamente");

        // Listar arriendos
        for (Arriendo a : dao.listarArriendos()) {

            System.out.println(
                    a.getCodigoArriendo() + " - " +
                            a.getCliente().getNombre() + " - " +
                            a.getPatente() + " - " +
                            a.getEstado() + " - $" +
                            a.calcularTotal()
            );
        }

        // Buscar arriendo
        Arriendo encontrado = dao.buscarArriendo("ARR-9999");

        if (encontrado != null) {
            System.out.println("Arriendo encontrado: "
                    + encontrado.getCodigoArriendo());
        }

        // Actualizar arriendo
        auto.setCantidadDias(5);
        dao.actualizarArriendo(auto);

        System.out.println("Días actualizados: "
                + dao.buscarArriendo("ARR-9999").getCantidadDias());

        // Avanzar estado
        gestion.avanzarEstado(auto);
        dao.actualizarArriendo(auto);

        System.out.println("Estado actualizado: "
                + dao.buscarArriendo("ARR-9999").getEstado());

        // Eliminar arriendos
        dao.eliminarArriendo("ARR-9999");
        dao.eliminarArriendo("ARR-9998");

        if (dao.buscarArriendo("ARR-9999") == null &&
                dao.buscarArriendo("ARR-9998") == null) {

            System.out.println("Arriendos eliminados correctamente");
        }

        // Eliminar cliente de prueba
        clienteDAO.eliminarCliente("CLI-9999");

        if (clienteDAO.buscarCliente("CLI-9999") == null) {
            System.out.println("Cliente eliminado correctamente");
        }
    }
}