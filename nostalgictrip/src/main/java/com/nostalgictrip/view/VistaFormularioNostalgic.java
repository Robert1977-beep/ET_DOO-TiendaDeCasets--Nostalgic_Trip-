package com.nostalgictrip.view;

import com.nostalgictrip.controller.CassetteController;
import com.nostalgictrip.model.Album;
import com.nostalgictrip.model.Cassette;
import com.nostalgictrip.model.EdicionColeccion;
import com.nostalgictrip.model.Recopilatorio;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class VistaFormularioNostalgic {

    private final CassetteController controller;

    private ComboBox<String> cmbTipo;
    private TextField txtCodigo;
    private TextField txtTitulo;
    private TextField txtArtista;
    private TextField txtAnio;
    private TextField txtDuracionMin;
    private TextField txtDiasArriendo;
    private TextField txtTarifaDiaria;
    private TextField txtEstado;
    private TextField txtRutCliente;

    private VBox panelAlbum;
    private TextField txtGenero;
    private TextField txtCantidadPistas;

    private VBox panelRecopilatorio;
    private TextField txtCantidadArtistas;
    private TextField txtDecada;

    private VBox panelEdicionColeccion;
    private TextField txtNumeroEdicion;
    private TextField txtConservacion;

    private String codigoSeleccionado = null;
    private String ultimoErrorLocal = "";

    public VistaFormularioNostalgic(CassetteController controller) {
        this.controller = controller;
    }

    public VBox crearComponente() {
        Label lblTituloSeccion = new Label("Datos del Cassette");
        lblTituloSeccion.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("ALBUM", "RECOPILATORIO", "EDICION_COLECCION");
        cmbTipo.setValue("ALBUM");
        cmbTipo.setMaxWidth(Double.MAX_VALUE);

        txtCodigo = new TextField();
        txtCodigo.setPromptText("Ej: CAS-001");

        txtTitulo = new TextField();
        txtTitulo.setPromptText("Ej: Thriller");

        txtArtista = new TextField();
        txtArtista.setPromptText("Ej: Michael Jackson");

        txtAnio = new TextField();
        txtAnio.setPromptText("Ej: 1982");

        txtDuracionMin = new TextField();
        txtDuracionMin.setPromptText("Ej: 42");

        txtDiasArriendo = new TextField();
        txtDiasArriendo.setPromptText("Ej: 3");

        txtTarifaDiaria = new TextField();
        txtTarifaDiaria.setPromptText("Ej: 2500");

        txtEstado = new TextField();
        txtEstado.setPromptText("Reserva / Arrendado / Devuelto");

        txtRutCliente = new TextField();
        txtRutCliente.setPromptText("Ej: 18.456.789-K");

        txtGenero = new TextField();
        txtGenero.setPromptText("Ej: Pop");
        txtCantidadPistas = new TextField();
        txtCantidadPistas.setPromptText("Ej: 9");
        panelAlbum = new VBox(5,
                new Label("Género:"), txtGenero,
                new Label("Cantidad de pistas:"), txtCantidadPistas
        );

        txtCantidadArtistas = new TextField();
        txtCantidadArtistas.setPromptText("Ej: 8");
        txtDecada = new TextField();
        txtDecada.setPromptText("Ej: 80s");
        panelRecopilatorio = new VBox(5,
                new Label("Cantidad de artistas:"), txtCantidadArtistas,
                new Label("Década:"), txtDecada
        );

        txtNumeroEdicion = new TextField();
        txtNumeroEdicion.setPromptText("Ej: 1");
        txtConservacion = new TextField();
        txtConservacion.setPromptText("Ej: Excelente");
        panelEdicionColeccion = new VBox(5,
                new Label("Número de edición:"), txtNumeroEdicion,
                new Label("Conservación:"), txtConservacion
        );

        actualizarVisibilidadTipo();
        cmbTipo.setOnAction(e -> actualizarVisibilidadTipo());

        VBox formulario = new VBox(6,
                lblTituloSeccion,
                new Label("Tipo:"), cmbTipo,
                new Label("Código:"), txtCodigo,
                new Label("Título:"), txtTitulo,
                new Label("Artista:"), txtArtista,
                new Label("Año:"), txtAnio,
                new Label("Duración (min):"), txtDuracionMin,
                new Label("Días arriendo:"), txtDiasArriendo,
                new Label("Tarifa diaria ($):"), txtTarifaDiaria,
                new Label("Estado:"), txtEstado,
                new Label("RUT Cliente:"), txtRutCliente,
                panelAlbum,
                panelRecopilatorio,
                panelEdicionColeccion
        );
        formulario.setPrefWidth(340);
        return formulario;
    }

    public boolean guardarDesdeFormulario() {
        String tipo = cmbTipo.getValue();
        String rutCliente = txtRutCliente.getText();

        if ("ALBUM".equals(tipo)) {
            return controller.registrarAlbum(
                    txtCodigo.getText(), txtTitulo.getText(), txtArtista.getText(),
                    txtAnio.getText(), txtDuracionMin.getText(), txtDiasArriendo.getText(),
                    txtTarifaDiaria.getText(), txtEstado.getText(),
                    txtGenero.getText(), txtCantidadPistas.getText(),rutCliente
            );
        } else if ("RECOPILATORIO".equals(tipo)) {
            return controller.registrarRecopilatorio(
                    txtCodigo.getText(), txtTitulo.getText(), txtArtista.getText(),
                    txtAnio.getText(), txtDuracionMin.getText(), txtDiasArriendo.getText(),
                    txtTarifaDiaria.getText(), txtEstado.getText(),
                    txtCantidadArtistas.getText(), txtDecada.getText(), rutCliente
            );
        } else if ("EDICION_COLECCION".equals(tipo)) {
            return controller.registrarEdicionColeccion(
                    txtCodigo.getText(), txtTitulo.getText(), txtArtista.getText(),
                    txtAnio.getText(), txtDuracionMin.getText(), txtDiasArriendo.getText(),
                    txtTarifaDiaria.getText(), txtEstado.getText(),
                    txtNumeroEdicion.getText(), txtConservacion.getText(), rutCliente
            );
        }

        ultimoErrorLocal = "Selecciona un tipo de cassette válido.";
        return false;
    }

    public boolean actualizarDesdeFormulario() {
        if (codigoSeleccionado == null) {
            ultimoErrorLocal = "Selecciona primero un cassette en la tabla.";
            return false;
        }

        try {
            String tipo = cmbTipo.getValue();
            String titulo = txtTitulo.getText().trim();
            String artista = txtArtista.getText().trim();
            int anio = Integer.parseInt(txtAnio.getText().trim());
            int duracion = Integer.parseInt(txtDuracionMin.getText().trim());
            int dias = Integer.parseInt(txtDiasArriendo.getText().trim());
            double tarifa = Double.parseDouble(txtTarifaDiaria.getText().trim());
            String estado = txtEstado.getText().trim();
            String rutTexto = txtRutCliente.getText().trim();
            String rutCliente = rutTexto.isEmpty() ? null : rutTexto;

            Cassette editado = null;
            if ("ALBUM".equals(tipo)) {
                editado = new Album(codigoSeleccionado, titulo, artista, anio, duracion, dias, tarifa, estado,
                        txtGenero.getText().trim(), Integer.parseInt(txtCantidadPistas.getText().trim()));
            } else if ("RECOPILATORIO".equals(tipo)) {
                editado = new Recopilatorio(codigoSeleccionado, titulo, artista, anio, duracion, dias, tarifa, estado,
                        Integer.parseInt(txtCantidadArtistas.getText().trim()), txtDecada.getText().trim());
            } else if ("EDICION_COLECCION".equals(tipo)) {
                editado = new EdicionColeccion(codigoSeleccionado, titulo, artista, anio, duracion, dias, tarifa, estado,
                        Integer.parseInt(txtNumeroEdicion.getText().trim()), txtConservacion.getText().trim());
            }

            if (editado == null) {
                ultimoErrorLocal = "Tipo de cassette no válido para actualizar.";
                return false;
            }
            editado.setRutCliente(rutCliente);
            return controller.actualizarCassette(editado);
        } catch (NumberFormatException e) {
            ultimoErrorLocal = "Revisa los campos numéricos antes de actualizar.";
            return false;
        }
    }

    public void rellenarDesdeCassette(Cassette seleccionado) {
        if (seleccionado == null) {
            return;
        }
        ultimoErrorLocal = "";
        codigoSeleccionado = seleccionado.getCodigo();
        txtCodigo.setText(seleccionado.getCodigo());
        txtCodigo.setDisable(true);
        txtTitulo.setText(seleccionado.getTitulo());
        txtArtista.setText(seleccionado.getArtista());
        txtAnio.setText(String.valueOf(seleccionado.getAnio()));
        txtDuracionMin.setText(String.valueOf(seleccionado.getDuracionMin()));
        txtDiasArriendo.setText(String.valueOf(seleccionado.getDiasArriendo()));
        txtTarifaDiaria.setText(String.valueOf(seleccionado.getTarifaDiaria()));
        txtEstado.setText(seleccionado.getEstado());
        txtRutCliente.setText(seleccionado.getRutCliente() != null ? seleccionado.getRutCliente() : "");

        limpiarSubcampos();

        if (seleccionado instanceof Album album) {
            cmbTipo.setValue("ALBUM");
            txtGenero.setText(album.getGenero());
            txtCantidadPistas.setText(String.valueOf(album.getCantidadPistas()));
        } else if (seleccionado instanceof Recopilatorio rec) {
            cmbTipo.setValue("RECOPILATORIO");
            txtCantidadArtistas.setText(String.valueOf(rec.getCantidadArtistas()));
            txtDecada.setText(rec.getDecada());
        } else if (seleccionado instanceof EdicionColeccion ed) {
            cmbTipo.setValue("EDICION_COLECCION");
            txtNumeroEdicion.setText(String.valueOf(ed.getNumeroEdicion()));
            txtConservacion.setText(ed.getConservacion());
        }

        actualizarVisibilidadTipo();
    }

    public void limpiarFormulario() {
        ultimoErrorLocal = "";
        codigoSeleccionado = null;
        txtCodigo.setDisable(false);
        cmbTipo.setValue("ALBUM");
        actualizarVisibilidadTipo();

        txtCodigo.clear();
        txtTitulo.clear();
        txtArtista.clear();
        txtAnio.clear();
        txtDuracionMin.clear();
        txtDiasArriendo.clear();
        txtTarifaDiaria.clear();
        txtEstado.clear();
        txtRutCliente.clear();
        limpiarSubcampos();
    }

    public String getRutCliente() {
        return txtRutCliente != null ? txtRutCliente.getText().trim() : "";
    }

    public String getCodigoSeleccionado() {
        return codigoSeleccionado;
    }

    public String getMensajeResultado() {
        if (ultimoErrorLocal != null && !ultimoErrorLocal.isBlank()) {
            return ultimoErrorLocal;
        }
        return controller.getUltimoMensaje();
    }

    private void limpiarSubcampos() {
        txtGenero.clear();
        txtCantidadPistas.clear();
        txtCantidadArtistas.clear();
        txtDecada.clear();
        txtNumeroEdicion.clear();
        txtConservacion.clear();
    }

    private void actualizarVisibilidadTipo() {
        String tipo = cmbTipo.getValue();
        boolean esAlbum = "ALBUM".equals(tipo);
        boolean esRecopilatorio = "RECOPILATORIO".equals(tipo);
        boolean esEdicion = "EDICION_COLECCION".equals(tipo);

        panelAlbum.setVisible(esAlbum);
        panelAlbum.setManaged(esAlbum);

        panelRecopilatorio.setVisible(esRecopilatorio);
        panelRecopilatorio.setManaged(esRecopilatorio);

        panelEdicionColeccion.setVisible(esEdicion);
        panelEdicionColeccion.setManaged(esEdicion);
    }
}