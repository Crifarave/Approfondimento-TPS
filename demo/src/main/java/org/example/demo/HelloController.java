package org.example.demo;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.awt.event.ActionEvent;
import java.io.IOException;

public class HelloController {
    private boolean stato = true;


    @FXML
    private Label PROGETTOINFORMATICA;

    @FXML
    protected void onHelloButtonClick(javafx.event.ActionEvent event) throws IOException {
        try {
            // 1. Carica il nuovo file FXML
            Parent newRoot = FXMLLoader.load(getClass().getResource("NuovaScena.fxml"));
            Scene newScene = new Scene(newRoot);

            // 2. Ottieni lo Stage (finestra) attuale
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // 3. Imposta la nuova scena
            window.setScene(newScene);
            window.show();
        } catch (IOException e) {
            e.printStackTrace();

        }
    }
    @FXML
    private Label labelHCI;

    @FXML
    private Label labelGUI;

    @FXML
    private Label labelJavaFX;

    @FXML
    private Label labelImplementazione;

    @FXML
    private Label labelFXML;

    @FXML
    private Label labelFonti;

    @FXML
    private void toggleHCI() {
        if (labelHCI.isVisible()==false){
            labelHCI.setVisible(true);
        }else {
            labelHCI.setVisible(false);
        }
    }

    @FXML
    private void toggleGUI() {
        if (labelGUI.isVisible()==false){
            labelGUI.setVisible(true);
        }else {
            labelGUI.setVisible(false);
        }
    }

    @FXML
    private void toggleJavaFX() {
        if (labelJavaFX.isVisible()==false){
            labelJavaFX.setVisible(true);
        }else {
            labelJavaFX.setVisible(false);
        }
    }

    @FXML
    private void toggleImplementazione() {
        if (labelImplementazione.isVisible()==false){
            labelImplementazione.setVisible(true);
        }else {
            labelImplementazione.setVisible(false);
        }
    }

    @FXML
    private void toggleFXML() {
        if (labelFXML.isVisible()==false){
            labelFXML.setVisible(true);
        }else {
            labelFXML.setVisible(false);
        }
    }

    @FXML
    private void toggleFonti() {
        if (labelFonti.isVisible()==false){
            labelFonti.setVisible(true);
        }else {
            labelFonti.setVisible(false);
        }
    }
}
