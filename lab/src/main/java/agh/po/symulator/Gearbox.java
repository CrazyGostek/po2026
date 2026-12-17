package agh.po.symulator;

import java.math.BigDecimal;

public class Gearbox extends Component {
    public Gearbox(String name, String model, String manufacturer, int weight, float price, int currentGear, int gearsAmount, Clutch clutch) {
        super(name, model, manufacturer, weight, price);
        this.currentGear = currentGear;
        this.gearsAmount = gearsAmount;
        this.currentTransmission = 0;
        this.clutch = clutch;
        weight += clutch.getWeight();
    }

    public class ClutchNotPressedException extends RuntimeException {
        public ClutchNotPressedException(String message) {
            super(message);
        }
    }

    public class MaxGearReachedException extends RuntimeException {
        public MaxGearReachedException(String message) {
            super(message);
        }
    }

    public class MinGearReachedException extends RuntimeException {
        public MinGearReachedException(String message) {
            super(message);
        }
    }

    private int currentGear, gearsAmount;
    private double currentTransmission;
    private double[] transmissionRates = {0, 3.82, 2.11, 1.35, 0.97, 0.78, 0.65};

    public Clutch clutch;

    public void gearUp() {
        try {
            if (clutch.getClutchesState())
                throw new ClutchNotPressedException("Nie można zmienić biegu bez podniesionego sprzęgła!");
            if (currentGear == gearsAmount)
                throw new MaxGearReachedException("Nie można juz wyżej zmienić biegu!");
            ++this.currentGear;
            this.currentTransmission = transmissionRates[currentGear];
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void gearDown() {
        try {
            if (clutch.getClutchesState())
                throw new ClutchNotPressedException("Nie można zmienić biegu bez podniesionego sprzęgła!");
            if (currentGear == 0)
                throw new MinGearReachedException("Nie można juz niżej zmienić biegu!");
            --this.currentGear;
            this.currentTransmission = transmissionRates[currentGear];
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void setNeutral() {
        this.currentGear = 0;
    }

    public int getCurrentGear() {
        return this.currentGear;
    }

    public double getCurrentTransmission() {
        return this.currentTransmission;
    }
}
