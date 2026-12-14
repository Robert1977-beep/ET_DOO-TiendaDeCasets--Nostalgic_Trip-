package com.nostalgictrip.view;

import com.nostalgictrip.controller.CassetteController;
import com.nostalgictrip.model.Album;
import com.nostalgictrip.model.Cassette;
import com.nostalgictrip.model.EdicionColeccion;
import com.nostalgictrip.model.Recopilatorio;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class VistaPrincipalNostalgic {

    private final CassetteController controller;
    private final VistaFormularioNostalgic vistaFormulario;

    private TableView<Cassette> tablaCassettes;
    private Label lblEstado;

    public VistaPrincipalNostalgic(CassetteController controller2) {
        this.controller = new CassetteController();
        this.vistaFormulario = new VistaFormularioNostalgic(this.controller);
    }

    public Scene crearEscena() {
        Label lblTitulo = new Label("Nostalgic Trip — Catálogo y Arriendo de Cassettes");
        lblTitulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        VBox panelFormulario = vistaFormulario.crearComponente();

        Button btnGuardar = new Button("Guardar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");

        btnGuardar.setOnAction(e -> accionGuardar());
        btnActualizar.setOnAction(e -> accionActualizar());
        btnEliminar.setOnAction(e -> accionEliminar());
        btnLimpiar.setOnAction(e -> accionLimpiar());

        HBox filaBotones = new HBox(8, btnGuardar, btnActualizar, btnEliminar, btnLimpiar);

        lblEstado = new Label("Listo.");
        lblEstado.setWrapText(true);

        VBox columnaIzquierda = new VBox(10, panelFormulario, filaBotones, lblEstado);
        VBox columnaDerecha = crearPanelTabla();

        HBox.setHgrow(columnaDerecha, Priority.ALWAYS);

        HBox cuerpo = new HBox(20, columnaIzquierda, columnaDerecha);
        VBox.setVgrow(cuerpo, Priority.ALWAYS);

        VBox raiz = new VBox(12, lblTitulo, cuerpo);
        raiz.setPadding(new Insets(20));

        cargarDatosEnTabla();

        return new Scene(raiz, 1240, 640);
    }

    private VBox crearPanelTabla() {
        Label lblSubtitulo = new Label("Cassettes Registrados en Oracle");
        lblSubtitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        tablaCassettes = new TableView<>();

        TableColumn<Cassette, String> colCodigo = new TableColumn<>("Código");
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colCodigo.setPrefWidth(95);

        TableColumn<Cassette, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(obtenerTipoTexto(cell.getValue())));
        colTipo.setPrefWidth(135);

        TableColumn<Cassette, String> colTitulo = new TableColumn<>("Título");
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colTitulo.setPrefWidth(165);

        TableColumn<Cassette, String> colArtista = new TableColumn<>("Artista");
        colArtista.setCellValueFactory(new PropertyValueFactory<>("artista"));
        colArtista.setPrefWidth(145);

        TableColumn<Cassette, String> colDetalle = new TableColumn<>("Detalle");
        colDetalle.setCellValueFactory(cell -> new SimpleStringProperty(obtenerDetalleTexto(cell.getValue())));
        colDetalle.setPrefWidth(195);

        TableColumn<Cassette, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colEstado.setPrefWidth(100);

        TableColumn<Cassette, String> colRutCliente = new TableColumn<>("RUT Cliente");
        colRutCliente.setCellValueFactory(cell -> {
            String rut = cell.getValue().getRutCliente();
            return new SimpleStringProperty((rut == null || rut.isBlank()) ? "-" : rut);
        });
        colRutCliente.setPrefWidth(120);

        TableColumn<Cassette, String> colCosto = new TableColumn<>("Costo Arriendo");
        colCosto.setCellValueFactory(cell ->
                new SimpleStringProperty(String.format("$%.0f", controller.calcularCostoArriendo(cell.getValue())))
        );
        colCosto.setPrefWidth(115);

        tablaCassettes.getColumns().add(colCodigo);
        tablaCassettes.getColumns().add(colTipo);
        tablaCassettes.getColumns().add(colTitulo);
        tablaCassettes.getColumns().add(colArtista);
        tablaCassettes.getColumns().add(colDetalle);
        tablaCassettes.getColumns().add(colEstado);
        tablaCassettes.getColumns().add(colRutCliente);
        tablaCassettes.getColumns().add(colCosto);

        tablaCassettes.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                vistaFormulario.rellenarDesdeCassette(seleccionado);
                lblEstado.setText("Editando cassette " + seleccionado.getCodigo());
            }
        });

        VBox.setVgrow(tablaCassettes, Priority.ALWAYS);
        return new VBox(10, lblSubtitulo, tablaCassettes);
    }

    private void accionGuardar() {
        boolean exito = vistaFormulario.guardarDesdeFormulario();
        lblEstado.setText(vistaFormulario.getMensajeResultado());
        if (exito) {
            vistaFormulario.limpiarFormulario();
            tablaCassettes.getSelectionModel().clearSelection();
            cargarDatosEnTabla();
        }
    }

    private void accionActualizar() {
        boolean exito = vistaFormulario.actualizarDesdeFormulario();
        lblEstado.setText(vistaFormulario.getMensajeResultado());
        if (exito) {
            vistaFormulario.limpiarFormulario();
            tablaCassettes.getSelectionModel().clearSelection();
            cargarDatosEnTabla();
        }
    }

    private void accionEliminar() {
        String codigo = vistaFormulario.getCodigoSeleccionado();
        if (codigo == null || codigo.isBlank()) {
            lblEstado.setText("Selecciona primero un cassette en la tabla.");
            return;
        }

        boolean exito = controller.eliminarCassette(codigo);
        lblEstado.setText(controller.getUltimoMensaje());
        if (exito) {
            vistaFormulario.limpiarFormulario();
            tablaCassettes.getSelectionModel().clearSelection();
            cargarDatosEnTabla();
        }
    }

    private void accionLimpiar() {
        vistaFormulario.limpiarFormulario();
        tablaCassettes.getSelectionModel().clearSelection();
        lblEstado.setText("Formulario limpio.");
    }

    public void cargarDatosEnTabla() {
        ObservableList<Cassette> datos = FXCollections.observableArrayList(controller.obtenerCassettes());
        tablaCassettes.setItems(datos);
    }

    private String obtenerTipoTexto(Cassette c) {
        if (c instanceof Album) return "ALBUM";
        if (c instanceof Recopilatorio) return "RECOPILATORIO";
        if (c instanceof EdicionColeccion) return "EDICION_COLECCION";
        return "CASSETTE";
    }

    private String obtenerDetalleTexto(Cassette c) {
        if (c instanceof Album a) {
            return a.getGenero() + " | " + a.getCantidadPistas() + " pistas";
        }
        if (c instanceof Recopilatorio r) {
            return "Década " + r.getDecada() + " | " + r.getCantidadArtistas() + " artistas";
        }
        if (c instanceof EdicionColeccion e) {
            return "Ed. #" + e.getNumeroEdicion() + " | " + e.getConservacion();
        }
        return "";
    }
}