package Trabajo.arriendoaustral.dao;

import Trabajo.arriendoaustral.Model.*;
import Trabajo.arriendoaustral.conexion.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class ArriendoDAOMySQL implements ArriendoDAO {
    private final ClienteDAO clienteDAO = new ClienteDaoMySQL();

    // Listar arriendos
    @Override
    public List<Arriendo> listarArriendos() {

        List<Arriendo> arriendos = new ArrayList<>();

        String listar = "SELECT * FROM arriendo ORDER BY codigo_arriendo";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(listar);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                arriendos.add(leerArriendo(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar arriendos", e);
        }

        return arriendos;
    }

    // Agregar arriendo
    @Override
    public void agregarArriendo(Arriendo arriendo) {

        String agregar = "INSERT INTO arriendo (codigo_cliente, patente, "
                + "cantidad_dias, valor_diario, estado, tipo_vehiculo, "
                + "cantidad_puertas, transmision, traccion, capacidad_carga, "
                + "codigo_arriendo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(agregar)) {

            
            asignarDatos(ps, arriendo);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al agregar arriendo", e);
        }
    }

    // Buscar arriendo
    @Override
    public Arriendo buscarArriendo(String codigoArriendo) {

        String buscar = "SELECT * FROM arriendo WHERE codigo_arriendo = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(buscar)) {

            ps.setString(1, codigoArriendo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return leerArriendo(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar arriendo", e);
        }

        return null;
    }

    // Actualizar arriendo
    @Override
    public void actualizarArriendo(Arriendo a) {

        String actualizar = "UPDATE arriendo SET codigo_cliente = ?, "
                + "patente = ?, cantidad_dias = ?, valor_diario = ?, "
                + "estado = ?, tipo_vehiculo = ?, cantidad_puertas = ?, "
                + "transmision = ?, traccion = ?, capacidad_carga = ? "
                + "WHERE codigo_arriendo = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(actualizar)) {

            asignarDatos(ps, a);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar arriendo", e);
        }
    }

    // Eliminar arriendo
    @Override
    public void eliminarArriendo(String codigoArriendo) {

        String eliminar = "DELETE FROM arriendo WHERE codigo_arriendo = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(eliminar)) {

            ps.setString(1, codigoArriendo);

            if (ps.executeUpdate() == 0) {
                throw new IllegalArgumentException("Arriendo no encontrado");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar arriendo", e);
        }
    }

    // Obtener los datos de MySQL
    private Arriendo leerArriendo(ResultSet rs) throws SQLException {

        String codigo = rs.getString("codigo_arriendo");
        String patente = rs.getString("patente");
        int dias = rs.getInt("cantidad_dias");
        int valor = rs.getInt("valor_diario");
        String tipo = rs.getString("tipo_vehiculo");

        Cliente cliente = clienteDAO.buscarCliente(
                rs.getString("codigo_cliente"));

        if (cliente == null) {
            throw new IllegalArgumentException("Falta el cliente de " + codigo);
        }

        Arriendo a;

        if ("Auto".equals(tipo)) {

            a = new ArriendoAuto(
                    codigo, patente, cliente, dias, valor, "Reservado",
                    rs.getInt("cantidad_puertas"),
                    rs.getString("transmision")
            );

        } else if ("Camioneta".equals(tipo)) {

            a = new ArriendoCamioneta(
                    codigo, patente, cliente, dias, valor, "Reservado",
                    rs.getString("traccion"),
                    rs.getInt("capacidad_carga")
            );

        } else {
            throw new IllegalArgumentException("Tipo de vehículo inválido");
        }

        a.setEstado(rs.getString("estado"));

        return a;
    }

    // Asignar datos para agregar y actualizar
    private void asignarDatos(PreparedStatement ps, Arriendo a)
            throws SQLException {

        ps.setString(1, a.getCliente().getCodigoCliente());
        ps.setString(2, a.getPatente());
        ps.setInt(3, a.getCantidadDias());
        ps.setInt(4, a.getValorDiario());
        ps.setString(5, a.getEstado());

        if (a instanceof ArriendoAuto) {

            ArriendoAuto auto = (ArriendoAuto) a;

            ps.setString(6, "Auto");
            ps.setInt(7, auto.getCantidadPuertas());
            ps.setString(8, auto.getTransmision());
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.INTEGER);

        } else if (a instanceof ArriendoCamioneta) {

            ArriendoCamioneta camioneta = (ArriendoCamioneta) a;

            ps.setString(6, "Camioneta");
            ps.setNull(7, Types.INTEGER);
            ps.setNull(8, Types.VARCHAR);
            ps.setString(9, camioneta.getTraccion());
            ps.setInt(10, camioneta.getCapacidadCarga());

        } else {
            throw new IllegalArgumentException("Tipo de vehículo inválido");
        }

        ps.setString(11, a.getCodigoArriendo());
    }
}
