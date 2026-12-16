package Trabajo.arriendoaustral.prueba.opp;

import Trabajo.arriendoaustral.Model.Cliente;
import Trabajo.arriendoaustral.dao.ClienteDaoMySQL;

public class PruebaCliente {

    public static void main(String[] args) {

        ClienteDaoMySQL dao = new ClienteDaoMySQL();

        // Comprobar códigos disponibles
        if (dao.buscarCliente("CLI-9999") != null ||
                dao.buscarCliente("CLI-9998") != null) {

            System.out.println("Los códigos de prueba no están disponibles");
            return;
        }

        // Agregar clientes
        Cliente cliente = new Cliente("CLI-9999", "Diego");
        Cliente cliente1 = new Cliente("CLI-9998", "Brandon");

        dao.agregarCliente(cliente);
        dao.agregarCliente(cliente1);

        // Listar clientes
        for (Cliente c : dao.listarClientes()) {
            System.out.println(c.getCodigoCliente() + " - " + c.getNombre());
        }

        // Buscar clientes
        Cliente encontrado = dao.buscarCliente("CLI-9999");
        Cliente encontrado1 = dao.buscarCliente("CLI-9998");

        System.out.println("Cliente encontrado: " + encontrado.getNombre());
        System.out.println("Cliente encontrado: " + encontrado1.getNombre());

        // Actualizar clientes
        cliente.setNombre("Diego Reyes");
        cliente1.setNombre("Brandon Galea");

        dao.actualizarCliente(cliente);
        dao.actualizarCliente(cliente1);

        System.out.println("Nombre actualizado: "
                + dao.buscarCliente("CLI-9999").getNombre());

        System.out.println("Nombre actualizado: "
                + dao.buscarCliente("CLI-9998").getNombre());

        // Eliminar clientes
        dao.eliminarCliente("CLI-9999");
        dao.eliminarCliente("CLI-9998");

        if (dao.buscarCliente("CLI-9999") == null &&
                dao.buscarCliente("CLI-9998") == null) {

            System.out.println("Ambos clientes eliminados correctamente");
        }
    }
}