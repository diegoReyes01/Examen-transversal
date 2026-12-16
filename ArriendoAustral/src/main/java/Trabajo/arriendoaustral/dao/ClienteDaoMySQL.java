package Trabajo.arriendoaustral.dao;

import Trabajo.arriendoaustral.Model.Cliente;
import Trabajo.arriendoaustral.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDaoMySQL implements ClienteDAO {
    @Override
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();

        String listar = "SELECT * FROM cliente";

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(listar); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente cliente = new Cliente(rs.getString("codigo_cliente"), rs.getString("nombre"));
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar clientes", e);
        }
        return clientes;
    }

    @Override
    public void agregarCliente(Cliente cliente) {
        String agregar = "INSERT INTO  cliente (codigo_cliente, nombre)  values (?,?)";
        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(agregar))
             {
            ps.setString(1, cliente.getCodigoCliente());
            ps.setString(2, cliente.getNombre());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al Agregar cliente", e);
        }
    }


    @Override
    public Cliente buscarCliente(String codigoCliente) {
        String buscar = "SELECT * FROM cliente WHERE codigo_cliente = ?";
        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(buscar)) {
            ps.setString(1, codigoCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(rs.getString("codigo_cliente"), rs.getString("nombre"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("ERROR al buscar cliente", e);
        }
        return null;
    }

    @Override
    public void actualizarCliente(Cliente cliente) {
        String actualizar = "UPDATE cliente SET nombre =? WHERE codigo_cliente =?";
        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(actualizar)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getCodigoCliente());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("ERROR al actualizar cliente",e);
        }

    }

    @Override
    public void eliminarCliente(String codigoCliente) {
        String eliminar = "DELETE FROM cliente WHERE codigo_cliente =?";
        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(eliminar)) {
            ps.setString(1, codigoCliente);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar cliente", e);
        }

    }
}
