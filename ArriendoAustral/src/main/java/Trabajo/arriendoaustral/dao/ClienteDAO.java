package Trabajo.arriendoaustral.dao;

import Trabajo.arriendoaustral.Model.Cliente;
import java.util.List;

public interface ClienteDAO {

    void agregarCliente(Cliente cliente);

    List<Cliente> listarClientes();

    Cliente buscarCliente(String codigoCliente);

    void actualizarCliente(Cliente cliente);

    void eliminarCliente(String codigoCliente);
}