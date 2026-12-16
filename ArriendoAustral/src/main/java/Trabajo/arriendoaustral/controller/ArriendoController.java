package Trabajo.arriendoaustral.controller;

import Trabajo.arriendoaustral.Model.*;
import Trabajo.arriendoaustral.dao.*;
import javafx.beans.property.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class ArriendoController {
    private final ClienteDAO clienteDAO = new ClienteDaoMySQL();
    private final ArriendoDAO arriendoDAO = new ArriendoDAOMySQL();
    private final GestionArriendos gestion = new GestionArriendos();
    private List<Cliente> clientes = List.of();
    private Arriendo enEdicion;

    @FXML
    private TextField txtCodigoCliente, txtNombreCliente, txtCodigoArriendo;
    @FXML
    private TextField txtPatente, txtCantidadDias, txtValorDiario, txtEstado;
    @FXML
    private TextField txtCantidadPuertas, txtCapacidadCarga;
    @FXML
    private ComboBox<String> cmbClienteExistente, cmbTipoVehiculo;
    @FXML
    private ComboBox<String> cmbTransmision, cmbTraccion;
    @FXML
    private Label lblTotal;
    @FXML
    private Button btnRegistrar;
    @FXML
    private TableView<Arriendo> tblArriendos;
    @FXML
    private TableColumn<Arriendo, String> colCliente, colTipo;
    @FXML
    private TableColumn<Arriendo, Integer> colTotal;

    @FXML
    private void initialize() {
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getNombre()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(gestion.obtenerTipo(c.getValue())));
        colTotal.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularTotal()));
        tblArriendos.setRowFactory(tabla -> new TableRow<Arriendo>() {
            @Override
            protected void updateItem(Arriendo a, boolean vacia) {
                super.updateItem(a, vacia);
                getStyleClass().removeAll("reservado", "curso", "devuelto");
                if (vacia || a == null) return;
                if ("Reservado".equals(a.getEstado())) getStyleClass().add("reservado");
                if ("En curso".equals(a.getEstado())) getStyleClass().add("curso");
                if ("Devuelto".equals(a.getEstado())) getStyleClass().add("devuelto");
            }
        });
        recargar();
    }

    private void recargar() {
        try {
            clientes = new java.util.ArrayList<>(clienteDAO.listarClientes());
            tblArriendos.getItems().setAll(arriendoDAO.listarArriendos());
            cmbClienteExistente.getItems().setAll("Nuevo cliente");
            for (Cliente c : clientes) cmbClienteExistente.getItems().add(c.getCodigoCliente());
            limpiar();
        } catch (RuntimeException e) {
            mostrarError(e);
        }
    }

    @FXML
    private void seleccionarCliente() {
        int indice = cmbClienteExistente.getSelectionModel().getSelectedIndex();
        txtCodigoCliente.setEditable(indice <= 0);
        txtNombreCliente.setEditable(indice <= 0);
        if (indice <= 0) {
            txtCodigoCliente.clear();
            txtNombreCliente.clear();
        } else {
            Cliente cliente = clientes.get(indice - 1);
            txtCodigoCliente.setText(cliente.getCodigoCliente());
            txtNombreCliente.setText(cliente.getNombre());
        }
    }

    @FXML
    private void seleccionarTipo() {
        String tipo = cmbTipoVehiculo.getValue();
        txtCantidadPuertas.setDisable(!"Auto".equals(tipo));
        cmbTransmision.setDisable(!"Auto".equals(tipo));
        txtCapacidadCarga.setDisable(!"Camioneta".equals(tipo));
        cmbTraccion.setDisable(!"Camioneta".equals(tipo));
    }

    private int numero(TextField campo) {
        return Integer.parseInt(campo.getText().trim());
    }

    private Arriendo leerFormulario() {
        Cliente cliente = new Cliente(txtCodigoCliente.getText().trim().toUpperCase(), txtNombreCliente.getText().trim());
        String codigo = txtCodigoArriendo.getText().trim().toUpperCase();
        String patente = txtPatente.getText().trim().toUpperCase();
        int dias = numero(txtCantidadDias);
        int valor = numero(txtValorDiario);
        Arriendo a;
        if ("Auto".equals(cmbTipoVehiculo.getValue())) {
            a = new ArriendoAuto(codigo, patente, cliente, dias, valor, "Reservado",
                    numero(txtCantidadPuertas), cmbTransmision.getValue());
        } else if ("Camioneta".equals(cmbTipoVehiculo.getValue())) {
            a = new ArriendoCamioneta(codigo, patente, cliente, dias, valor, "Reservado",
                    cmbTraccion.getValue(), numero(txtCapacidadCarga));
        } else throw new IllegalArgumentException("Seleccione un vehículo.");
        if (enEdicion != null) a.setEstado(enEdicion.getEstado());
        gestion.validarArriendo(a);
        return a;
    }

    @FXML
    private void calcular() {
        try {
            lblTotal.setText("$" + leerFormulario().calcularTotal());
        } catch (RuntimeException e) {
            mostrarError(e);
        }
    }

    @FXML
    private void guardar() {
        try {
            Arriendo a = leerFormulario();
            gestion.validarGuardado(a, enEdicion, arriendoDAO.listarArriendos());
            if ("Nuevo cliente".equals(cmbClienteExistente.getValue())) {
                String codigo = a.getCliente().getCodigoCliente();
                gestion.validarClienteNuevo(clienteDAO.buscarCliente(codigo));
                clienteDAO.agregarCliente(a.getCliente());
                clientes.add(a.getCliente());
                cmbClienteExistente.getItems().add(codigo);
                cmbClienteExistente.setValue(codigo);
            }
            if (enEdicion == null) arriendoDAO.agregarArriendo(a);
            else arriendoDAO.actualizarArriendo(a);
            recargar();
        } catch (RuntimeException e) {
            mostrarError(e);
        }
    }

    private Arriendo seleccionado() {
        Arriendo a = tblArriendos.getSelectionModel().getSelectedItem();
        if (a == null) new Alert(Alert.AlertType.WARNING, "Seleccione un arriendo.").showAndWait();
        return a;
    }

    @FXML
    private void modificar() {
        Arriendo a = seleccionado();
        if (a == null) return;
        enEdicion = a;
        cmbClienteExistente.setValue(a.getCliente().getCodigoCliente());
        seleccionarCliente();
        txtCodigoArriendo.setEditable(false);
        txtCodigoArriendo.setText(a.getCodigoArriendo());
        txtPatente.setText(a.getPatente());
        txtCantidadDias.setText(String.valueOf(a.getCantidadDias()));
        txtValorDiario.setText(String.valueOf(a.getValorDiario()));
        txtEstado.setText(a.getEstado());
        limpiarVehiculo();
        cmbTipoVehiculo.setValue(gestion.obtenerTipo(a));
        if (a instanceof ArriendoAuto) {
            ArriendoAuto auto = (ArriendoAuto) a;
            txtCantidadPuertas.setText(String.valueOf(auto.getCantidadPuertas()));
            cmbTransmision.setValue(auto.getTransmision());
        } else if (a instanceof ArriendoCamioneta) {
            ArriendoCamioneta camioneta = (ArriendoCamioneta) a;
            txtCapacidadCarga.setText(String.valueOf(camioneta.getCapacidadCarga()));
            cmbTraccion.setValue(camioneta.getTraccion());
        }
        lblTotal.setText("$" + a.calcularTotal());
        btnRegistrar.setText("Guardar cambios");
    }

    @FXML
    private void eliminar() {
        Arriendo a = seleccionado();
        if (a == null) return;
        Alert aviso = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar " + a.getCodigoArriendo() + "?");
        if (aviso.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) return;
        try {
            arriendoDAO.eliminarArriendo(a.getCodigoArriendo());
            recargar();
        } catch (RuntimeException e) {
            mostrarError(e);
        }
    }

    @FXML
    private void avanzarEstado() {
        Arriendo a = seleccionado();
        if (a == null) return;
        try {
            Arriendo actual = arriendoDAO.buscarArriendo(a.getCodigoArriendo());
            gestion.avanzarEstado(actual);
            arriendoDAO.actualizarArriendo(actual);
            recargar();
        } catch (RuntimeException e) {
            mostrarError(e);
        }
    }

    private void limpiarVehiculo() {
        txtCantidadPuertas.clear();
        txtCapacidadCarga.clear();
        cmbTransmision.setValue(null);
        cmbTraccion.setValue(null);
    }

    @FXML
    private void limpiar() {
        enEdicion = null;
        btnRegistrar.setText("Registrar");
        cmbClienteExistente.setValue("Nuevo cliente");
        seleccionarCliente();
        txtCodigoArriendo.setEditable(true);
        txtCodigoArriendo.clear();
        txtPatente.clear();
        txtCantidadDias.clear();
        txtValorDiario.clear();
        limpiarVehiculo();
        cmbTipoVehiculo.setValue(null);
        seleccionarTipo();
        txtEstado.setText("Reservado");
        lblTotal.setText("0");
        tblArriendos.getSelectionModel().clearSelection();
    }

    private void mostrarError(RuntimeException e) {
        String mensaje = e.getMessage();
        if (e instanceof NumberFormatException) mensaje = "Ingrese números enteros válidos.";
        new Alert(Alert.AlertType.ERROR, mensaje).showAndWait();
    }
}
