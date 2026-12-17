package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class SimulatorController {

    @FXML
    private TextField modelTextField;
    @FXML
    private TextField manufacturerTextField;
    @FXML
    private TextField registrationTextField;
    @FXML
    private TextField weightTextField;
    @FXML
    private TextField speedTextField;
    @FXML
    private TextField positionTextField;

    @FXML
    private TextField gearCurrentTextField;
    @FXML
    private TextField gearModelTextField;
    @FXML
    private TextField gearManufacturerTextField;
    @FXML
    private TextField gearNameTextField;
    @FXML
    private TextField gearPriceTextField;
    @FXML
    private TextField gearWeightTextField;

    @FXML
    private TextField engineRpmTextField;
    @FXML
    private TextField engineModelTextField;
    @FXML
    private TextField engineManufacturerTextField;
    @FXML
    private TextField engineNameTextField;
    @FXML
    private TextField enginePriceTextField;
    @FXML
    private TextField engineWeightTextField;

    @FXML
    private TextField clutchStateTextField;
    @FXML
    private TextField clutchModelTextField;
    @FXML
    private TextField clutchManufacturerTextField;
    @FXML
    private TextField clutchNameTextField;
    @FXML
    private TextField clutchPriceTextField;
    @FXML
    private TextField clutchWeightTextField;

    @FXML
    private ComboBox<Car> carComboBox;
    @FXML
    private ImageView carImageView;
    @FXML
    private GridPane carGrid;
    @FXML
    private GridPane gearGrid;
    @FXML
    private GridPane engineGrid;
    @FXML
    private GridPane clutchGrid;

    private Car activeCar;

    private void clearFields() {
        for (GridPane gridPane : List.of(carGrid, gearGrid, engineGrid, clutchGrid)) {
            for (Node node : gridPane.getChildren()) {
                if (node instanceof TextField field)
                    field.clear();
            }
        }
    }

    private void onFocusOut(TextField field, Runnable updateAction) {
        String[] previousValue = {field.getText()};
        field.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (isNowFocused)
                previousValue[0] = field.getText();
            try {
                if (!isNowFocused && activeCar != null) {
                    updateAction.run();
                    refresh();
                }
            } catch (Exception exception) {
                showAlert("Wpisano wartość tekstową w polu liczbowym lub pole jest puste!");
                field.setText(previousValue[0]);
            }
        });
    }

    @FXML
    public void initialize() {
        carComboBox.setConverter(new javafx.util.StringConverter<>() {
            @Override
            public String toString(Car car) {
                return car == null ? "" : car.getModel();
            }

            @Override
            public Car fromString(String string) {
                return null;
            }
        });

        carComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldCar, newCar) -> {
            activeCar = newCar;
            refresh();
        });

        onFocusOut(modelTextField, () -> {
            activeCar.setModel(modelTextField.getText());
            int index = carComboBox.getSelectionModel().getSelectedIndex();
            carComboBox.getItems().set(index, activeCar);
            carComboBox.getSelectionModel().select(index);

        });

        onFocusOut(registrationTextField, () -> activeCar.setRegNumber(registrationTextField.getText()));
        onFocusOut(weightTextField, () -> activeCar.setWeight(Integer.parseInt(weightTextField.getText().trim())));
        onFocusOut(positionTextField, () -> {
            String[] coordinates = positionTextField.getText().split(",");
            activeCar.getPosition().setPosition(Double.parseDouble(coordinates[0].trim()), Double.parseDouble(coordinates[1].trim()));
        });

        onFocusOut(gearNameTextField, () -> activeCar.getGearbox().setName(gearNameTextField.getText()));
        onFocusOut(gearPriceTextField, () -> activeCar.getGearbox().setPrice(Float.parseFloat(gearPriceTextField.getText().trim())));
        onFocusOut(gearWeightTextField, () -> activeCar.getGearbox().setWeight(Integer.parseInt(gearWeightTextField.getText().trim())));

        onFocusOut(engineNameTextField, () -> activeCar.getEngine().setName(engineNameTextField.getText()));
        onFocusOut(enginePriceTextField, () -> activeCar.getEngine().setPrice(Float.parseFloat(enginePriceTextField.getText().trim())));
        onFocusOut(engineWeightTextField, () -> activeCar.getEngine().setWeight(Integer.parseInt(engineWeightTextField.getText().trim())));

        onFocusOut(clutchNameTextField, () -> activeCar.getGearbox().clutch.setName(clutchNameTextField.getText()));
        onFocusOut(clutchPriceTextField, () -> activeCar.getGearbox().clutch.setPrice(Float.parseFloat(clutchPriceTextField.getText().trim())));
        onFocusOut(clutchWeightTextField, () -> activeCar.getGearbox().clutch.setWeight(Integer.parseInt(clutchWeightTextField.getText().trim())));

        Position position = new Position(0, 0);
        Engine engine = new Engine("1.9 TDI", "12345", "Volkswagen", 270, 2500, 5000, 600);
        Clutch clutch = new Clutch("Crazy Clutch", "54321", "Volkswagen", 10, 700, false);
        Gearbox gearbox = new Gearbox("Crazy Gearbox", "15243", "Volkswagen", 200, 2000, 0, 6, clutch);

        Car defaultCar = new Car(false, "KBR49T1", 200, "Volkswagen", "Golf IV", 1300, position, engine, gearbox);

        carComboBox.getItems().add(defaultCar);
        carComboBox.getSelectionModel().select(defaultCar);
        activeCar = defaultCar;
        carImageView.setTranslateX(activeCar.getPosition().getX());
        carImageView.setTranslateY(activeCar.getPosition().getY());

        refresh();
    }

    private void refresh() {
        if (activeCar == null) {
            clearFields();
            return;
        }

        carImageView.setTranslateX(activeCar.getPosition().getX());
        carImageView.setTranslateY(activeCar.getPosition().getY());

        modelTextField.setText(activeCar.getModel());
        registrationTextField.setText(activeCar.getRegNumber());
        modelTextField.setText(activeCar.getModel());
        manufacturerTextField.setText(activeCar.getManufacturer());
        weightTextField.setText(String.valueOf(activeCar.getWeight()));
        speedTextField.setText(String.format("%.1f", activeCar.getCurrentSpeed()));

        Gearbox gearbox = activeCar.getGearbox();
        gearNameTextField.setText(gearbox.getName());
        gearModelTextField.setText(gearbox.getModel());
        gearManufacturerTextField.setText(gearbox.getManufacturer());
        gearPriceTextField.setText(String.valueOf(gearbox.getPrice()));
        gearWeightTextField.setText(String.valueOf(gearbox.getWeight()));
        gearCurrentTextField.setText(String.valueOf(gearbox.getCurrentGear()));

        Engine engine = activeCar.getEngine();
        engineNameTextField.setText(engine.getName());
        engineModelTextField.setText(engine.getModel());
        engineManufacturerTextField.setText(engine.getManufacturer());
        enginePriceTextField.setText(String.valueOf(engine.getPrice()));
        engineWeightTextField.setText(String.valueOf(engine.getWeight()));
        engineRpmTextField.setText(String.valueOf(engine.getRpm()));

        Clutch clutch = gearbox.clutch;
        clutchNameTextField.setText(clutch.getName());
        clutchModelTextField.setText(clutch.getModel());
        clutchManufacturerTextField.setText(clutch.getManufacturer());
        clutchPriceTextField.setText(String.valueOf(clutch.getPrice()));
        clutchWeightTextField.setText(String.valueOf(clutch.getWeight()));
        clutchStateTextField.setText(clutch.getClutchesState() ? "Wciśnięte" : "Zwolnione");

        carImageView.setLayoutX(activeCar.getPosition().getX());
        carImageView.setLayoutY(activeCar.getPosition().getY());
    }

    static public void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void onStartButton() {
        if (activeCar == null) return;
        activeCar.startCar();
        refresh();
    }

    @FXML
    private void onStopButton() {
        if (activeCar == null) return;
        activeCar.stopCar();
        refresh();
    }

    @FXML
    private void onGearUpButton() {
        if (activeCar == null) return;
        try {
            activeCar.getGearbox().gearUp();
        } catch (Exception exception) {
            showAlert(exception.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        if (activeCar == null) return;
        try {
            activeCar.getGearbox().gearDown();
        } catch (Exception exception) {
            showAlert(exception.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGasUpButton() {
        if (activeCar == null) return;
        try {
            activeCar.getEngine().increaseRpm(300);
        } catch (Exception exception) {
            showAlert(exception.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGasDownButton() {
        if (activeCar == null) return;
        try {
            activeCar.getEngine().lowerRpm(300);
        } catch (Exception exception) {
            showAlert(exception.getMessage());
        }
        refresh();
    }

    @FXML
    private void onPressClutchButton() {
        if (activeCar == null) return;
        activeCar.getGearbox().clutch.disengageClutch();
        refresh();
    }

    @FXML
    private void onReleaseClutchButton() {
        if (activeCar == null) return;
        activeCar.getGearbox().clutch.engageClutch();
        refresh();
    }

    @FXML
    private void onCarSelected() {
        activeCar = carComboBox.getSelectionModel().getSelectedItem();
        refresh();
    }

    @FXML
    private void onAddCarButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("add-new-car-view.fxml"));
        Stage dialogStage = new Stage();
        dialogStage.setTitle("Dodaj nowe auto");
        dialogStage.initModality(Modality.APPLICATION_MODAL);
        dialogStage.setScene(new Scene(loader.load()));
        dialogStage.showAndWait();

        AddNewCarController controller = loader.getController();
        Car newCar = controller.getCreatedCar();
        if (newCar != null) {
            clearFields();
            carComboBox.getItems().add(newCar);
            carComboBox.getSelectionModel().select(newCar);
            activeCar = newCar;
            refresh();
        }
    }

    @FXML
    private void onRemoveCarButton() {
        if (activeCar == null) return;
        carComboBox.getItems().remove(activeCar);
        activeCar = carComboBox.getSelectionModel().getSelectedItem();
        refresh();
    }

    @FXML
    private void onGoToButton() {
        activeCar.getPosition().move(1, activeCar.getCurrentSpeed(), activeCar.getPosition());
    }
}