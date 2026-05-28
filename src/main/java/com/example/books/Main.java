package com.example.books;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        System.out.println("START METHOD REACHED");

        System.out.println(getClass().getResource("/fxml/dashboard.fxml"));

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/dashboard.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Books I Already Read");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) { launch(); } }