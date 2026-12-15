package Trabajo.arriendoaustral.controller;

import Trabajo.arriendoaustral.Model.*;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Optional;

public class ArriendoController {

    // Datos del cliente
    @FXML private TextField txtCodigoCliente;
    @FXML private TextField txtNombreCliente;
    @FXML private ComboBox<String> cmbClienteExistente;

    // Datos del arriendo
    @FXML private TextField txtCodigoArriendo;
    @FXML private TextField txtPatente;
    @FXML private TextField txtCantidadDias;
    @FXML private TextField txtValorDiario;
    @FXML private ComboBox<String> cmbEstado;

    // Datos del vehículo
    @FXML private ComboBox<String> cmbTipoVehiculo;
    @FXML private TextField txtCantidadPuertas;
    @FXML private ComboBox<String> cmbTransmision;
    @FXML private TextField txtCapacidadCarga;
    @FXML private ComboBox<String> cmbTraccion;

    // Total y búsqueda
    @FXML private Label lblTotal;
    @FXML private TextField txtBuscar;
    @FXML private Button btnRegistrar;
    @FXML private Button btnActualizar;

    // Tabla y columnas
    @FXML private TableView<Arriendo> tblArriendos;
    @FXML private TableColumn<Arriendo, String> colCodigo;
    @FXML private TableColumn<Arriendo, String> colCliente;
    @FXML private TableColumn<Arriendo, String> colPatente;
    @FXML private TableColumn<Arriendo, String> colTipo;
    @FXML private TableColumn<Arriendo, Integer> colDias;
    @FXML private TableColumn<Arriendo, Integer> colValorDiario;
    @FXML private TableColumn<Arriendo, Integer> colTotal;
    @FXML private TableColumn<Arriendo, String> colEstado;

    // Gestión y contadores
    private final GestionArriendos gestion = new GestionArriendos();
    private int contadorCliente = 1;
    private int contadorArriendo = 1;
    private Arriendo arriendoEnEdicion = null;

    // Inicializar interfaz
    @FXML
    public void initialize() {
        cmbTipoVehiculo.getItems().setAll("Auto", "Camioneta");
        cmbTransmision.getItems().setAll("Manual", "Automatica");
        cmbTraccion.getItems().setAll("Simple", "Doble");
        cmbEstado.getItems().setAll("Reservado", "En curso", "Devuelto");
        cmbClienteExistente.getItems().setAll("Nuevo cliente");

        txtCodigoCliente.setEditable(false);
        txtCodigoArriendo.setEditable(false);
        cmbEstado.setDisable(true);

        configurarTabla();
        configurarColores();
        limpiar();
    }

    // Generar código o seleccionar cliente existente
    @FXML
    private void generarCliente() {
        Cliente cliente = gestion.buscarCliente(cmbClienteExistente.getValue());

        if (cliente == null) {
            txtCodigoCliente.setText(String.format("CLI-%04d", contadorCliente));
            txtNombreCliente.clear();
            txtNombreCliente.setEditable(true);
        } else {
            txtCodigoCliente.setText(cliente.getCodigoCliente());
            txtNombreCliente.setText(cliente.getNombre());
            txtNombreCliente.setEditable(false);
        }
    }

    // Habilitar campos según el vehículo
    @FXML
    private void generarTipo() {
        boolean auto = "Auto".equals(cmbTipoVehiculo.getValue());
        boolean camioneta = "Camioneta".equals(cmbTipoVehiculo.getValue());

        txtCantidadPuertas.setDisable(!auto);
        cmbTransmision.setDisable(!auto);
        txtCapacidadCarga.setDisable(!camioneta);
        cmbTraccion.setDisable(!camioneta);
    }

    // Obtener cliente nuevo o registrado
    private Cliente obtenerCliente() {
        String codigo = txtCodigoCliente.getText();
        Cliente cliente = gestion.buscarCliente(codigo);

        if (cliente == null) {
            cliente = new Cliente(codigo, txtNombreCliente.getText().trim());
        }

        return cliente;
    }

    // Crear objeto de arriendo
    private Arriendo crearArriendo() {
        String codigo = txtCodigoArriendo.getText();
        String patente = txtPatente.getText().trim();
        String tipo = cmbTipoVehiculo.getValue();

        Cliente cliente = obtenerCliente();

        int dias = Integer.parseInt(txtCantidadDias.getText().trim());
        int valor = Integer.parseInt(txtValorDiario.getText().trim());

        if (codigo.length() != 8 || cliente.getCodigoCliente().length() != 8) {
            throw new IllegalArgumentException("No hay códigos disponibles.");
        }

        if (patente.isEmpty()) {
            throw new IllegalArgumentException("Ingrese la patente.");
        }

        if (dias < 1 || dias > 90) {
            throw new IllegalArgumentException("Ingrese entre 1 y 90 días.");
        }

        if (valor < 1000 || valor > 1000000) {
            throw new IllegalArgumentException("Valor diario fuera del rango permitido.");
        }

        if ("Auto".equals(tipo)) {
            int puertas = Integer.parseInt(txtCantidadPuertas.getText().trim());
            String transmision = cmbTransmision.getValue();

            if (puertas < 2 || puertas > 5) {
                throw new IllegalArgumentException("Ingrese entre 2 y 5 puertas.");
            }

            if (transmision == null) {
                throw new IllegalArgumentException("Seleccione la transmisión.");
            }

            return new ArriendoAuto(codigo, patente, cliente, dias,
                    valor, "Reservado", puertas, transmision);
        }

        if ("Camioneta".equals(tipo)) {
            int carga = Integer.parseInt(txtCapacidadCarga.getText().trim());
            String traccion = cmbTraccion.getValue();

            if (carga < 100 || carga > 3500) {
                throw new IllegalArgumentException("Carga entre 100 y 3500 kg.");
            }

            if (traccion == null) {
                throw new IllegalArgumentException("Seleccione la tracción.");
            }

            return new ArriendoCamioneta(codigo, patente, cliente, dias,
                    valor, "Reservado", traccion, carga);
        }

        throw new IllegalArgumentException("Seleccione un vehículo.");
    }

    // Calcular costo total
    @FXML
    private void calcular() {
        try {
            Arriendo arriendo = crearArriendo();
            lblTotal.setText("$" + arriendo.calcularTotal());
        } catch (IllegalArgumentException e) {
            mostrarError(e);
        }
    }

    // Registrar arriendo
    @FXML
    private void registrar() {
        try {
            Arriendo arriendo = crearArriendo();
            Cliente cliente = arriendo.getCliente();

            gestion.agregarArriendo(arriendo);

            if (gestion.buscarCliente(cliente.getCodigoCliente()) == null) {
                gestion.agregarCliente(cliente);
                cmbClienteExistente.getItems().add(cliente.getCodigoCliente());
                contadorCliente++;
            }

            contadorArriendo++;

            actualizarTabla();
            limpiar();

            mostrarMensaje(Alert.AlertType.INFORMATION,
                    "Arriendo registrado correctamente.");

        } catch (IllegalArgumentException e) {
            mostrarError(e);
        }
    }

    // Cargar datos del arriendo seleccionado en el formulario para modificar
    @FXML
    private void modificar() {
        Arriendo arriendo = tblArriendos.getSelectionModel().getSelectedItem();

        if (arriendo == null) {
            mostrarMensaje(Alert.AlertType.ERROR, "Seleccione un arriendo.");
            return;
        }

        arriendoEnEdicion = arriendo;

        // Cargar cliente
        cmbClienteExistente.setValue(arriendo.getCliente().getCodigoCliente());
        txtCodigoCliente.setText(arriendo.getCliente().getCodigoCliente());
        txtNombreCliente.setText(arriendo.getCliente().getNombre());
        txtNombreCliente.setEditable(false);

        // Cargar datos del arriendo
        txtCodigoArriendo.setText(arriendo.getCodigoArriendo());
        txtPatente.setText(arriendo.getPatente());
        txtCantidadDias.setText(String.valueOf(arriendo.getCantidadDias()));
        txtValorDiario.setText(String.valueOf(arriendo.getValorDiario()));
        cmbEstado.setValue(arriendo.getEstado());

        // Cargar datos según el tipo de vehículo
        if (arriendo instanceof ArriendoAuto) {
            ArriendoAuto auto = (ArriendoAuto) arriendo;
            cmbTipoVehiculo.setValue("Auto");
            generarTipo();
            txtCantidadPuertas.setText(String.valueOf(auto.getCantidadPuertas()));
            cmbTransmision.setValue(auto.getTransmision());
            txtCapacidadCarga.clear();
            cmbTraccion.setValue(null);
        } else if (arriendo instanceof ArriendoCamioneta) {
            ArriendoCamioneta camioneta = (ArriendoCamioneta) arriendo;
            cmbTipoVehiculo.setValue("Camioneta");
            generarTipo();
            txtCapacidadCarga.setText(String.valueOf(camioneta.getCapacidadCarga()));
            cmbTraccion.setValue(camioneta.getTraccion());
            txtCantidadPuertas.clear();
            cmbTransmision.setValue(null);
        }

        lblTotal.setText("$" + arriendo.calcularTotal());

        btnRegistrar.setDisable(true);
        btnActualizar.setDisable(false);
    }

    // Guardar cambios del arriendo en edición
    @FXML
    private void actualizar() {
        if (arriendoEnEdicion == null) {
            mostrarMensaje(Alert.AlertType.ERROR,
                    "Seleccione un arriendo y presione Modificar primero.");
            return;
        }

        try {
            Arriendo arriendoActualizado = crearArriendo();
            arriendoActualizado.setEstado(arriendoEnEdicion.getEstado());

            Cliente cliente = arriendoActualizado.getCliente();

            gestion.actualizarArriendo(arriendoActualizado);

            if (gestion.buscarCliente(cliente.getCodigoCliente()) == null) {
                gestion.agregarCliente(cliente);
                cmbClienteExistente.getItems().add(cliente.getCodigoCliente());
                contadorCliente++;
            }

            actualizarTabla();
            limpiar();

            mostrarMensaje(Alert.AlertType.INFORMATION,
                    "Arriendo actualizado correctamente.");

        } catch (IllegalArgumentException e) {
            mostrarError(e);
        }
    }

    // Eliminar arriendo seleccionado
    @FXML
    private void eliminar() {
        Arriendo arriendo = tblArriendos.getSelectionModel().getSelectedItem();

        if (arriendo == null) {
            mostrarMensaje(Alert.AlertType.ERROR, "Seleccione un arriendo.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Está seguro de eliminar el arriendo " + arriendo.getCodigoArriendo() + "?");

        Optional<ButtonType> resultado = confirmacion.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                gestion.eliminarArriendo(arriendo.getCodigoArriendo());
                actualizarTabla();
                limpiar();

                mostrarMensaje(Alert.AlertType.INFORMATION,
                        "Arriendo eliminado correctamente.");
            } catch (IllegalArgumentException e) {
                mostrarError(e);
            }
        }
    }

    // Buscar arriendo
    @FXML
    private void buscar() {
        Arriendo arriendo = gestion.buscarArriendo(txtBuscar.getText().trim());

        if (arriendo == null) {
            mostrarMensaje(Alert.AlertType.ERROR, "Arriendo no encontrado.");
        } else {
            tblArriendos.getSelectionModel().select(arriendo);
            tblArriendos.scrollTo(arriendo);
        }
    }

    // Cambiar estado del arriendo
    @FXML
    private void avanzarEstado() {
        Arriendo arriendo = tblArriendos.getSelectionModel().getSelectedItem();

        if (arriendo == null) {
            mostrarMensaje(Alert.AlertType.ERROR, "Seleccione un arriendo.");
            return;
        }

        try {
            if ("Reservado".equals(arriendo.getEstado())) {
                arriendo.setEstado("En curso");
            } else if ("En curso".equals(arriendo.getEstado())) {
                arriendo.setEstado("Devuelto");
            } else {
                throw new IllegalArgumentException("El arriendo ya fue devuelto.");
            }

            if (arriendo == arriendoEnEdicion) {
                cmbEstado.setValue(arriendo.getEstado());
            }

            tblArriendos.refresh();

        } catch (IllegalArgumentException e) {
            mostrarError(e);
        }
    }

    // Limpiar formulario y generar códigos
    @FXML
    private void limpiar() {
        arriendoEnEdicion = null;
        btnRegistrar.setDisable(false);
        btnActualizar.setDisable(true);

        cmbClienteExistente.setValue("Nuevo cliente");
        generarCliente();

        txtCodigoArriendo.setText(String.format("ARR-%04d", contadorArriendo));

        if (contadorArriendo <= 100) {
            txtPatente.setText(String.format("ABCD%02d", contadorArriendo - 1));
        } else {
            txtPatente.clear();
        }

        txtCantidadDias.clear();
        txtValorDiario.clear();
        txtCantidadPuertas.clear();
        txtCapacidadCarga.clear();
        txtBuscar.clear();

        cmbTipoVehiculo.setValue(null);
        cmbTransmision.setValue(null);
        cmbTraccion.setValue(null);
        cmbEstado.setValue("Reservado");

        lblTotal.setText("$0");
        tblArriendos.getSelectionModel().clearSelection();

        generarTipo();
    }

    // Actualizar tabla
    private void actualizarTabla() {
        tblArriendos.getItems().setAll(gestion.listarArriendos());
    }

    // Configurar columnas de la tabla
    private void configurarTabla() {
        colCodigo.setCellValueFactory(dato ->
                new ReadOnlyObjectWrapper<>(dato.getValue().getCodigoArriendo()));

        colCliente.setCellValueFactory(dato ->
                new ReadOnlyObjectWrapper<>(dato.getValue().getCliente().getNombre()));

        colPatente.setCellValueFactory(dato ->
                new ReadOnlyObjectWrapper<>(dato.getValue().getPatente()));

        colDias.setCellValueFactory(dato ->
                new ReadOnlyObjectWrapper<>(dato.getValue().getCantidadDias()));

        colValorDiario.setCellValueFactory(dato ->
                new ReadOnlyObjectWrapper<>(dato.getValue().getValorDiario()));

        colTotal.setCellValueFactory(dato ->
                new ReadOnlyObjectWrapper<>(dato.getValue().calcularTotal()));

        colEstado.setCellValueFactory(dato ->
                new ReadOnlyObjectWrapper<>(dato.getValue().getEstado()));

        colTipo.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof ArriendoAuto) {
                return new ReadOnlyObjectWrapper<>("Auto");
            }

            return new ReadOnlyObjectWrapper<>("Camioneta");
        });
    }

    // Requisito I2: colores según el estado
    private void configurarColores() {
        tblArriendos.setRowFactory(tabla -> new TableRow<Arriendo>() {

            @Override
            protected void updateItem(Arriendo arriendo, boolean vacia) {
                super.updateItem(arriendo, vacia);

                if (vacia || arriendo == null) {
                    setStyle("");
                } else if ("Reservado".equals(arriendo.getEstado())) {
                    setStyle("-fx-background-color: #FFF2CC;");
                } else if ("En curso".equals(arriendo.getEstado())) {
                    setStyle("-fx-background-color: #DDEBF7;");
                } else if ("Devuelto".equals(arriendo.getEstado())) {
                    setStyle("-fx-background-color: #E2F0D9;");
                } else {
                    setStyle("");
                }
            }
        });
    }

    // Mostrar mensajes
    private void mostrarMensaje(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setContentText(mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }

    // Mostrar errores de validación
    private void mostrarError(IllegalArgumentException e) {
        if (e instanceof NumberFormatException) {
            mostrarMensaje(Alert.AlertType.ERROR, "Ingrese números enteros válidos.");
        } else {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }
}