package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddNewCarController {
    @FXML
    private TextField carModelTextField;
    @FXML
    private TextField carManufacturerTextField;
    @FXML
    private TextField carRegistrationTextField;
    @FXML
    private TextField carWeightTextField;
    @FXML
    private TextField carMaxSpeedTextField;

    @FXML
    private TextField engineNameTextField;
    @FXML
    private TextField engineModelTextField;
    @FXML
    private TextField engineManufacturerTextField;
    @FXML
    private TextField enginePriceTextField;
    @FXML
    private TextField engineWeightTextField;

    @FXML
    private TextField gearNameTextField;
    @FXML
    private TextField gearModelTextField;
    @FXML
    private TextField gearManufacturerTextField;
    @FXML
    private TextField gearPriceTextField;
    @FXML
    private TextField gearWeightTextField;

    @FXML
    private TextField clutchNameTextField;
    @FXML
    private TextField clutchModelTextField;
    @FXML
    private TextField clutchManufacturerTextField;
    @FXML
    private TextField clutchPriceTextField;
    @FXML
    private TextField clutchWeightTextField;

    private Car createdCar;

    public Car getCreatedCar() {
        return createdCar;
    }

    @FXML
    private void onCreateButton() {
        try {
            String model = carModelTextField.getText().trim();
            String regNumber = carRegistrationTextField.getText().trim();
            String manufacturer = carManufacturerTextField.getText().trim();
            int carWeight = Integer.parseInt(carWeightTextField.getText().trim());
            int maxSpeed = Integer.parseInt(carMaxSpeedTextField.getText().trim());

            Clutch clutch = new Clutch(
                    clutchNameTextField.getText().trim(), clutchModelTextField.getText().trim(), clutchManufacturerTextField.getText().trim(),
                    Integer.parseInt(clutchWeightTextField.getText().trim()),
                    Float.parseFloat(clutchPriceTextField.getText().trim()),
                    false
            );

            Gearbox gearbox = new Gearbox(
                    gearNameTextField.getText().trim(), gearModelTextField.getText().trim(), gearManufacturerTextField.getText().trim(),
                    Integer.parseInt(gearWeightTextField.getText().trim()),
                    Float.parseFloat(gearPriceTextField.getText().trim()),
                    0, 6, clutch
            );

            Engine engine = new Engine(
                    engineNameTextField.getText().trim(), engineModelTextField.getText().trim(), engineManufacturerTextField.getText().trim(),
                    Integer.parseInt(engineWeightTextField.getText().trim()),
                    Float.parseFloat(enginePriceTextField.getText().trim()),
                    6000, 600
            );
            createdCar = new Car(false, regNumber, maxSpeed, manufacturer, model, carWeight, new Position(0, 0), engine, gearbox);
            closeWindow();
        } catch (NumberFormatException exception) {
            SimulatorController.showAlert("Wpisano wartość tekstową w polu liczbowym lub pole jest puste!");
        }
    }

    @FXML
    private void onCancelButton() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) carModelTextField.getScene().getWindow();
        stage.close();
    }
}