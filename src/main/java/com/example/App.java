package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
/**
 * Hello world!
 *
 */
public class App extends Application
{
    @Override
    public void start( Stage stage)
    {
        Label label = new Label("Hello , Javafx!");
        Button button = new Button("Click");

        button.setOnAction(e -> label.setText("Javafx is working"));

        Vbox layout = new Vbox(20);
        Layout.getChildren().addALL(label, button);

        Scene scene = new Scene(layout,400,250);

        stage.setTitle("")

    }
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
    }
}
