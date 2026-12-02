// package com.example;

// import javafx.application.Application;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.layout.VBox;
// import javafx.stage.Stage;
// /**
//  * Hello world!
//  *
//  */
// public class App extends Application
// {
//     @Override
//     public void start( Stage stage)
//     {
//         Label label = new Label("Hello , Javafx!");
//         Button button = new Button("Click");

//         button.setOnAction(e -> label.setText("Javafx is working"));

//         VBox layout = new VBox(20);
//         layout.getChildren().addAll(label, button);

//         Scene scene = new Scene(layout,400,250);

//         stage.setTitle("My first javafx app ");
//         stage.setScene(scene);
//         stage.show();

//     }
//     public static void main( String[] args )
//     {
//         launch(args);
//     }
// }



package com.example;

import javafx.application.Application;
import javafx.collections.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        // Stores processes and automatically updates the table
        ObservableList<Process> processes =
                FXCollections.observableArrayList();

        // Input fields
        TextField pidField = new TextField();
        pidField.setPromptText("Process ID");

        TextField arrivalField = new TextField();
        arrivalField.setPromptText("Arrival Time");

        TextField burstField = new TextField();
        burstField.setPromptText("Burst Time");

        Button addButton = new Button("Add Process");

        // Table creation
        TableView<Process> table = new TableView<>();
        table.setItems(processes);

        TableColumn<Process, Integer> pidCol =
                new TableColumn<>("PID");
        pidCol.setCellValueFactory(
                new PropertyValueFactory<>("pid"));

        TableColumn<Process, Integer> arrivalCol =
                new TableColumn<>("Arrival Time");
        arrivalCol.setCellValueFactory(
                new PropertyValueFactory<>("arrivalTime"));

        TableColumn<Process, Integer> burstCol =
                new TableColumn<>("Burst Time");
        burstCol.setCellValueFactory(
                new PropertyValueFactory<>("burstTime"));

        table.getColumns().addAll(pidCol, arrivalCol, burstCol);

        // Button functionality
        addButton.setOnAction(event -> {
            try {
                int pid = Integer.parseInt(pidField.getText());
                int arrival = Integer.parseInt(arrivalField.getText());
                int burst = Integer.parseInt(burstField.getText());

                if (arrival < 0 || burst <= 0) {
                    throw new IllegalArgumentException();
                }

                processes.add(new Process(pid, arrival, burst));

                pidField.clear();
                arrivalField.clear();
                burstField.clear();

            } catch (NumberFormatException e) {
                showAlert("Enter valid numeric values.");
            } catch (IllegalArgumentException e) {
                showAlert("Arrival time must be non-negative and burst time must be positive.");
            }
        });

        Label heading = new Label("CPU Scheduling Simulator");

        VBox layout = new VBox(
                12,
                heading,
                pidField,
                arrivalField,
                burstField,
                addButton,
                table
        );

        layout.setStyle("-fx-padding: 20;");

        Scene scene = new Scene(layout, 600, 450);

        stage.setTitle("CPU Scheduling Simulator");
        stage.setScene(scene);
        stage.show();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
