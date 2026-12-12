package com.nostalgictrip;

import com.nostalgictrip.controller.CassetteController;
import com.nostalgictrip.dao.CassetteDAOOracle;
import com.nostalgictrip.dao.ICassetteDAO;
import com.nostalgictrip.repository.CassetteRepository;
import com.nostalgictrip.view.VistaPrincipalNostalgic;

import javafx.application.Application;
import javafx.scene.Scene;

import javafx.stage.Stage;

public class App extends Application{
    public void start(Stage primaryStage) {
        ICassetteDAO dao = new CassetteDAOOracle();
        CassetteRepository repository = new CassetteRepository(dao);
        CassetteController controller = new CassetteController(repository);

        VistaPrincipalNostalgic vistaPrincipal = new VistaPrincipalNostalgic(controller);
        Scene escena = vistaPrincipal.crearEscena();

        primaryStage.setTitle("Nostalgic Trip");
        primaryStage.setScene(escena);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
