package agh.po.symulator;

public class Car {
    public Car(boolean ignitionState, String regNumber, int maxSpeed, String model, int weight, Position position, Engine engine, Gearbox gearbox) {
        this.ignitionState = ignitionState;
        this.regNumber = regNumber;
        this.maxSpeed = maxSpeed;
        this.model = model;
        this.weight = weight;
        this.position = position;
        this.engine = engine;
        this.gearbox = gearbox;
    }

    boolean ignitionState;
    int maxSpeed;
    String model, regNumber;
    int weight;
    Position position;
    Engine engine;
    Gearbox gearbox;

    String carInfo() {
        return String.format("RPM: %s, Obecny bieg: %s, Stan sprzęgła: %s", engine.getRpm(), gearbox.getCurrentGear(), gearbox.clutch.getClutchesState() ? "Wciśnięte" : "Zwolnione");
    }

    void startCar() {
        engine.runEngine();
    }

    void stopCar() {
        engine.stopEngine();
        gearbox.setNeutral();
    }

    void goTo(double x, double y) {
        position.move(0.5, getCurrentSpeed(), new Position(x, y));
    }

    public int getWeight() {
        return this.weight + engine.getWeight() + gearbox.getWeight();
    }

    public double getCurrentSpeed() {
        return engine.getRpm() * gearbox.getCurrentTransmission() * 0.1;
    }
}
