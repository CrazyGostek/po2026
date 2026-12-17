package agh.po.symulator;

import agh.po.symulatorgui.CarListener;

import java.util.ArrayList;

public class Car {
    public Car(boolean ignitionState, String regNumber, int maxSpeed, String manufacturer, String model, int weight, Position position, Engine engine, Gearbox gearbox) {
        this.ignitionState = ignitionState;
        this.regNumber = regNumber;
        this.maxSpeed = maxSpeed;
        this.model = model;
        this.manufacturer = manufacturer;
        this.weight = weight;
        this.position = position;
        this.engine = engine;
        this.gearbox = gearbox;
    }

    boolean ignitionState;
    int maxSpeed;
    String model, regNumber, manufacturer;
    int weight;
    Position position;
    Engine engine;
    Gearbox gearbox;

    String carInfo() {
        return String.format("RPM: %s, Obecny bieg: %s, Stan sprzęgła: %s", engine.getRpm(), gearbox.getCurrentGear(), gearbox.clutch.getClutchesState() ? "Wciśnięte" : "Zwolnione");
    }

    public void startCar() {
        engine.runEngine();
    }

    public void stopCar() {
        engine.stopEngine();
        gearbox.setNeutral();
    }

    public void goTo(double x, double y) {
        position.move(0.5, getCurrentSpeed(), new Position(x, y));
    }

    public int getWeight() {
        return this.weight + engine.getWeight() + gearbox.getWeight();
    }

    public double getCurrentSpeed() {
        return engine.getRpm() * gearbox.getCurrentTransmission() * 0.1;
    }

    public String getModel() {
        return model;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public Engine getEngine() {
        return engine;
    }

    public Gearbox getGearbox() {
        return gearbox;
    }

    public Position getPosition() {
        return position;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setRegNumber(String regNumber) {
        this.regNumber = regNumber;
    }

    public void setModel(String model) {
        this.model = model;
    }

    private final ArrayList<CarListener> listeners = new ArrayList<>();

    public void addListener(CarListener listener) {
        listeners.add(listener);
    }

    public void removeListener(CarListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners() {
        for (CarListener listener : listeners) {
            listener.update();
        }
    }
}
