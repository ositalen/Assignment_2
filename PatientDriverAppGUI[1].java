package cmsc203;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/*
 * Class: CMSC203  32324
 * Instructor: Grigoriy Grinberg
 * Description: JavaFX application for Patient and Procedure objects.
 * Due: 2/23/26
 * Platform/compiler: Eclipse / JavaFX
 * I pledge that I have completed the programming assignment independently.
 * Print your Name here: Olha Sitalenko
 */

public class PatientDriverAppGUI extends Application {

    private Patient savedPatient;
    private Procedure proc1, proc2, proc3;

    private TextArea outputArea;

    // methods
    public String displayPatient(Patient p) {
        return p.toString();
    }

    public String displayProcedure(Procedure p) {
        return p.toString();
    }

    public double calculateTotalCharges(Procedure p1, Procedure p2, Procedure p3) {
        return p1.getCharges() + p2.getCharges() + p3.getCharges();
    }

    private Double parseChargeOrNull(String text) {
        try {
            return Double.parseDouble(text.trim());
        } catch (Exception e) {
            return null;
        }
    }

 
    private void addSimpleBorder(Region region) {
        region.setStyle("-fx-border-color: black; -fx-border-width: 1;");
    }

    @Override
    public void start(Stage stage) {

        // patient info
        Label patientTitle = new Label("Patient Information");

        GridPane patientGrid = new GridPane();
        patientGrid.setHgap(10);
        patientGrid.setVgap(8);

        TextField tfFirst = new TextField();
        TextField tfMiddle = new TextField();
        TextField tfLast = new TextField();
        TextField tfAddress = new TextField(); // street address
        TextField tfCity = new TextField();
        TextField tfState = new TextField();
        TextField tfZip = new TextField();
        TextField tfPhone = new TextField();
        TextField tfEmerName = new TextField();
        TextField tfEmerPhone = new TextField();

        int r = 0;
        patientGrid.add(new Label("First Name:"), 0, r); patientGrid.add(tfFirst, 1, r++);
        patientGrid.add(new Label("Middle Name:"), 0, r); patientGrid.add(tfMiddle, 1, r++);
        patientGrid.add(new Label("Last Name:"), 0, r); patientGrid.add(tfLast, 1, r++);
        patientGrid.add(new Label("Address:"), 0, r); patientGrid.add(tfAddress, 1, r++);
        patientGrid.add(new Label("City:"), 0, r); patientGrid.add(tfCity, 1, r++);
        patientGrid.add(new Label("State:"), 0, r); patientGrid.add(tfState, 1, r++);
        patientGrid.add(new Label("ZIP:"), 0, r); patientGrid.add(tfZip, 1, r++);
        patientGrid.add(new Label("Phone:"), 0, r); patientGrid.add(tfPhone, 1, r++);
        patientGrid.add(new Label("Emergency Name:"), 0, r); patientGrid.add(tfEmerName, 1, r++);
        patientGrid.add(new Label("Emergency Phone:"), 0, r); patientGrid.add(tfEmerPhone, 1, r++);

        Button btnSavePatient = new Button("Save Patient");

        VBox patientBox = new VBox(10, patientTitle, patientGrid, btnSavePatient);
        patientBox.setPadding(new Insets(10));
        addSimpleBorder(patientBox);
        patientBox.setPrefWidth(280);

        // procedure
        Label proceduresTitle = new Label("Procedures");

        // Procedure 1 UI
        ProcUI ui1 = new ProcUI("Procedure 1", "Save Procedure 1");
        // Procedure 2 UI
        ProcUI ui2 = new ProcUI("Procedure 2", "Save Procedure 2");
        // Procedure 3 UI
        ProcUI ui3 = new ProcUI("Procedure 3", "Save Procedure 3");

        HBox proceduresRow = new HBox(20, ui1.box, ui2.box, ui3.box);
        proceduresRow.setPadding(new Insets(10));

        VBox proceduresBox = new VBox(10, proceduresTitle, proceduresRow);
        proceduresBox.setPadding(new Insets(10));
        addSimpleBorder(proceduresBox);

        
        HBox topArea = new HBox(20, patientBox, proceduresBox);
        topArea.setPadding(new Insets(10));

       
        Button btnShowOutput = new Button("Show Output");
        Button btnExit = new Button("Exit");

        HBox bottomButtons = new HBox(10, btnShowOutput, btnExit);
        bottomButtons.setPadding(new Insets(10, 10, 0, 10));

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(220);

        VBox bottomArea = new VBox(10, bottomButtons, outputArea);
        bottomArea.setPadding(new Insets(10));
        addSimpleBorder(bottomArea);

        BorderPane root = new BorderPane();
        root.setCenter(topArea);
        root.setBottom(bottomArea);

        Scene scene = new Scene(root, 1000, 650);
        stage.setTitle("Patient & Procedure Info");
        stage.setScene(scene);
        stage.show();


        btnSavePatient.setOnAction(e -> {
            savedPatient = new Patient(
                    tfFirst.getText(),
                    tfMiddle.getText(),
                    tfLast.getText(),
                    tfAddress.getText(),
                    tfCity.getText(),
                    tfState.getText(),
                    tfZip.getText(),
                    tfPhone.getText(),
                    tfEmerName.getText(),
                    tfEmerPhone.getText()
            );
            outputArea.setText("Patient information saved.\n");
        });


        ui1.saveButton.setOnAction(e -> {
            Double ch = parseChargeOrNull(ui1.charge.getText());
            if (ch == null) {
                outputArea.setText("Procedure 1 charge must be a number.\n");
                return;
            }

            proc1 = new Procedure();
            proc1.setProcedureName(ui1.name.getText());
            proc1.setDate(ui1.date.getText());
            proc1.setPractitioner(ui1.practitioner.getText());
            proc1.setCharges(ch);

            outputArea.setText("Procedure 1 saved.\n");
        });

        ui2.saveButton.setOnAction(e -> {
            Double ch = parseChargeOrNull(ui2.charge.getText());
            if (ch == null) {
                outputArea.setText("Procedure 2 charge must be a number.\n");
                return;
            }

            proc2 = new Procedure(ui2.name.getText(), ui2.date.getText());
            proc2.setPractitioner(ui2.practitioner.getText());
            proc2.setCharges(ch);

            outputArea.setText("Procedure 2 saved.\n");
        });

  
        ui3.saveButton.setOnAction(e -> {
            Double ch = parseChargeOrNull(ui3.charge.getText());
            if (ch == null) {
                outputArea.setText("Procedure 3 charge must be a number.\n");
                return;
            }

            proc3 = new Procedure(
                    ui3.name.getText(),
                    ui3.date.getText(),
                    ui3.practitioner.getText(),
                    ch
            );

            outputArea.setText("Procedure 3 saved.\n");
        });

        btnShowOutput.setOnAction(e -> {
            if (savedPatient == null || proc1 == null || proc2 == null || proc3 == null) {
                outputArea.setText("Please make sure all information is saved before showing output.\n");
                return;
            }

            double total = calculateTotalCharges(proc1, proc2, proc3);

            StringBuilder sb = new StringBuilder();
            sb.append(displayPatient(savedPatient)).append("\n");
            sb.append("Procedure Information\n");
            sb.append("Name\tDate\tPractitioner\tCharges\n");
            sb.append(displayProcedure(proc1)).append("\n");
            sb.append(displayProcedure(proc2)).append("\n");
            sb.append(displayProcedure(proc3)).append("\n\n");

            sb.append("Total Charges: $").append(String.format("%,.2f", total)).append("\n\n");
            sb.append("The program was developed by a Student: Olha Sitalenko 02/23/26");

            outputArea.setText(sb.toString());
        });

        btnExit.setOnAction(e -> stage.close());
    }

    private class ProcUI {
        TextField name = new TextField();
        TextField date = new TextField();
        TextField practitioner = new TextField();
        TextField charge = new TextField();
        Button saveButton;
        VBox box;

        ProcUI(String title, String buttonText) {
            Label lblTitle = new Label(title);

            GridPane g = new GridPane();
            g.setHgap(8);
            g.setVgap(8);

            int r = 0;
            g.add(new Label("Name:"), 0, r); g.add(name, 1, r++);
            g.add(new Label("Date:"), 0, r); g.add(date, 1, r++);
            g.add(new Label("Practitioner:"), 0, r); g.add(practitioner, 1, r++);
            g.add(new Label("Charge ($):"), 0, r); g.add(charge, 1, r++);

            saveButton = new Button(buttonText);

            box = new VBox(10, lblTitle, g, saveButton);
            box.setPadding(new Insets(10));
            addSimpleBorder(box);
            box.setPrefWidth(220);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}