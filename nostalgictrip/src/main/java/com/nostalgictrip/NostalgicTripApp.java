package com.nostalgictrip;

import com.nostalgictrip.view.VistaPrincipalNostalgic;

import javafx.application.Application;
import javafx.stage.Stage;

public class NostalgicTripApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        VistaPrincipalNostalgic vistaPrincipal = new VistaPrincipalNostalgic();
        vistaPrincipal.mostrar(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}