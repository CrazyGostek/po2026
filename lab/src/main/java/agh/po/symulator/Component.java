package agh.po.symulator;

import java.math.BigDecimal;

public abstract class Component {
    public Component(String name, String model, String manufacturer, int weight, float price) {
        this.name = name;
        this.model = model;
        this.manufacturer = manufacturer;
        this.weight = weight;
        this.price = price;
    }

    protected String name, model, manufacturer;
    protected int weight;
    protected float price;

    public String getName() {
        return name;
    }

    public String getModel() {
        return model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getWeight() {
        return weight;
    }

    public float getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}
