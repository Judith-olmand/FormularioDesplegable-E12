package org.example;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Locale;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage){
        //Etiquetas
        Label pais = new Label("Pais: ");
        Label mostrarTexto = new Label(null);

        //Listas
        ComboBox<String> listaPaises = new ComboBox();
        for(String paises : Locale.getISOCountries()){
            Locale locale = new Locale("", paises);
            listaPaises.getItems().addAll(locale.getDisplayCountry());
        }

        //Botones
        Button btnGuardar = new Button("Guardar");

        /**
         * Función de pulsar el botón, si algún campo está vacío muestra un mensaje en la misma ventana
         * Modificando una etiqueta vacía por defecto
         * Si está todo completo muestra el nombre y el correo modificando el contenido de 2 etiquetas vacías por defecto
         */
        btnGuardar.setOnAction(e -> {
            if (listaPaises.getValue() == null){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("No se seleccionó ningun pais");
                alert.showAndWait();
                mostrarTexto.setText(null);
            } else {
                mostrarTexto.setText("Nombre:       " + listaPaises.getSelectionModel().getSelectedItem());
            }
        });

        //Caja para colocar los label vacíos en vertical
        VBox izquierda = new VBox(10);
        izquierda.getChildren().addAll(listaPaises,mostrarTexto);

        //Colocación en la ventana
        BorderPane root = new BorderPane();
        root.setBottom(btnGuardar); //El botón lo coloco abajo
        root.setLeft(izquierda); //La caja a la izquierda

        //El botón lo alineo a la derecha
        BorderPane.setAlignment(btnGuardar,Pos.BOTTOM_RIGHT);

        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Listado paises, Ejercicio 12");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
