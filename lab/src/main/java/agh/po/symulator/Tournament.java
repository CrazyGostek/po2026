package agh.po.symulator;

public class Tournament {
    public static void main(String[] args) {
        Position position = new Position(0, 0);
        Engine engine = new Engine("1.9 TDI", "X019J2", "Volkswagen", 270, 2500, 600, 5000);
        Clutch clutch = new Clutch("Crazy Clutch", "J09KL", "Volkswagen", 5, 700, false);
        Gearbox gearbox = new Gearbox("Crazy Gearbox", "2I189K", "Volkswagen", 200, 2000, 0, 6, clutch);
        Car car = new Car(false, "KBR89T1", 200, "Volkswagen", "Golf IV", 1300, position, engine, gearbox);
        car.engine.runEngine();
        car.gearbox.clutch.disengageClutch();
        car.gearbox.gearUp();
        car.gearbox.clutch.engageClutch();
        System.out.println(car.carInfo());
        car.goTo(100, 341);
    }
}
