package agh.po.symulator;

public class Engine extends Component {
    public Engine(String name, String model, String manufacturer, int weight, float price, int maxRpm, int minRpm) {
        super(name, model, manufacturer, weight, price);
        this.maxRpm = maxRpm;
        this.minRpm = minRpm;
    }

    private int maxRpm, minRpm, rpm;

    public void runEngine() {
        this.rpm = 900;
    }

    public void stopEngine() {
        this.rpm = 0;
    }

    public void increaseRpm(int rpm) {
        try {
            if (this.rpm + rpm >= maxRpm){
                this.rpm = maxRpm;
                throw new Exception("Nie można bardziej podnieść obrotów!");
            }
            this.rpm += rpm;
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }
    }

    public void lowerRpm(int rpm) {
        try {
            if (this.rpm - rpm <= minRpm) {
                this.rpm = minRpm;
                throw new Exception("Nie można bardziej obniżyc obrotów!");
            }
            this.rpm -= rpm;
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }
    }

    public int getRpm() {
        return rpm;
    }
}
