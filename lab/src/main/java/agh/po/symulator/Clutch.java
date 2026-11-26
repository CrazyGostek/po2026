package agh.po.symulator;

public class Clutch extends Component {
    public Clutch(String name, String model, String manufacturer, int weight, float price, boolean clutchesState) {
        super(name, model, manufacturer, weight, price);
        this.clutchesState = clutchesState;
    }

    private boolean clutchesState;

    void engageClutch() {
        this.clutchesState = true;
    }

    void disengageClutch() {
        this.clutchesState = false;
    }

    boolean getClutchesState(){
        return this.clutchesState;
    }
}
