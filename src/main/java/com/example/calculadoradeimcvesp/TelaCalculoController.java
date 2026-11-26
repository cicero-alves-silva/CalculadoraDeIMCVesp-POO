package com.example.calculadoradeimcvesp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TelaCalculoController {

    @FXML
    private Label lbResultado;

    @FXML
    private TextField tfAltura;

    @FXML
    private TextField tfPeso;

    @FXML
    void cliqueCalcular(ActionEvent event) {

    }

    @FXML
    void cliqueVoltar(ActionEvent event) {
        tfAltura.clear();
        tfPeso.clear();
        lbResultado.setText("");
        IMCApplication.trocarTela("PRINCIPAL", null);
    }

}
