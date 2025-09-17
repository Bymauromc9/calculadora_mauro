package com.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculadoraController {
      @FXML
      private TextField pantallaTextField;
 
      public void handleNumero(ActionEvent action){
            Button boton = (Button) action.getSource();
            String numero = boton.getText();

            pantallaTextField.setText(pantallaTextField.getText()+numero);

      }
}
