package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;
//import java.awt.*;
//import java.awt.TextField; --> No se necesitan estos imports
import javafx.scene.control.*;



public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {

        //Crear la cuadrícula
        primaryStage.setTitle("Formulario");
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        //Nombre
        Label nombreL = new Label("Nombre: ");
        TextField nombreT = new TextField();
        gridPane.add(nombreL, 0,0);
        gridPane.add(nombreT,1,0);

        //Correo
        Label correoL = new Label("Correo: ");
        TextField correoT = new TextField();
        gridPane.add(correoL,0,1);
        gridPane.add(correoT,1,1);

        Label passwordL = new Label("Contraseña: ");
        PasswordField passwordT = new PasswordField(); //Caja para meter la contraseña --> Con puntitos
        gridPane.add(passwordL,0,2);
        gridPane.add(passwordT,1,2);

        Button button = new Button("Enviar");
        gridPane.add(button,0,3);

        button.setOnAction(e -> {
            if (nombreT.getText().isEmpty() || correoT.getText().isEmpty() || passwordT.getText().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR); //Lanzar el mensaje de error si no uno de los campos está vacío
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Todos los campos deben ser completados");
                alert.showAndWait();
            } else {
                String nombre = nombreT.getText();
                String correo = correoT.getText();
                String password = passwordT.getText();

                System.out.println("Nombre: " + nombre);
                System.out.println("Correo: " + correo);
                System.out.println("Contraseña: " + password);

                Alert alert = new Alert(Alert.AlertType.INFORMATION); //mensaje de confirmación si están completados
                alert.setTitle("Enviado");
                alert.setHeaderText(null);
                alert.setContentText("Se han introducido los datos con éxito");
                alert.showAndWait();
            }
        });

        //Ventana
        Scene scene = new Scene(gridPane,300,200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
