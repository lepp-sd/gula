/*
 * File: MainController.java
 * Author: Lengyel Péter
 * Copyright: 2026, Lengyel Péter
 * Group: IIE
 * Date: 2026-12-05
 * Github: https://github.com/lepp-sd/
 * Licenc: MIT
 */

package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField sideField;

    @FXML
    private TextField heightField;

    @FXML
    private TextField volumeField;

    @FXML
    void onClickAboutButton(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Gula névjegye");
        alert.setContentText("Gula\nVerzió: 0.9\n" +
                "Copyright (c) 2026, Lengyel Péter\n" +
                "Szerző: Lengyel Péter\nMIT licence");
        alert.initOwner(App.currentStage);
        alert.show();
    }

    @FXML
    void onClickCalcButton(ActionEvent event) {
        GulaDto gulaDto = getData();
        boolean isGoodInput = isNotEmpty(gulaDto) && isNumber(gulaDto);

        Gula gula = new Gula();
        if (isGoodInput) {
            gula = new Gula(
                    Double.parseDouble(gulaDto.sideStr),
                    Double.parseDouble(gulaDto.heightStr));
            if (gula.isValidNumber()) {
                gula.calcVolume();
            } else {
                isGoodInput = false;
            }
        }

        showResult(isGoodInput, gula.getVolume());
    }

    private GulaDto getData() {
        GulaDto gulaDto = new GulaDto();
        gulaDto.sideStr = sideField.getText();
        gulaDto.heightStr = heightField.getText();
        return gulaDto;
    }

    private boolean isNotEmpty(GulaDto gulaDto) {
        if (gulaDto.sideStr == null || gulaDto.sideStr.isEmpty()
                || gulaDto.heightStr == null || gulaDto.heightStr.isEmpty()) {
            return false;
        }
        return true;
    }

    private boolean isNumber(GulaDto gulaDto) {
        String numberPattern = "(?:\\d+\\.?\\d*|\\.\\d+)";
        if (!gulaDto.sideStr.matches(numberPattern) ||
                !gulaDto.heightStr.matches(numberPattern)) {
            return false;
        }
        return true;
    }

    private void showResult(boolean isGoodInput, double volume) {
        if (isGoodInput) {
            volumeField.setText(Double.toString(volume));
        } else {
            showInputError();
        }
    }

    private void showInputError() {
        System.err.println("Hiba! A bemenet helytelen");
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Hiba");
        alert.setHeaderText("Beviteli hiba");
        alert.setContentText("Bátttya! Számokat adj meg!");
        alert.initOwner(App.currentStage);
        alert.show();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void onClickResetButton(ActionEvent event) {
        sideField.clear();
        heightField.clear();
        volumeField.clear();
    }
}
