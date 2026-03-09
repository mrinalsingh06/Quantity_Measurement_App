package UC15;

import java.io.Serializable;

public class QuantityModel <T extends IMeasurable> implements Serializable {

    private double value;
    private T unit;

    public QuantityModel() {}

    public QuantityModel(double value, T unit) {
        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public T getUnit() {
        return unit;
    }

    public void setUnit(T unit) {
        this.unit = unit;
    }

    public double toBaseUnit() {
        return unit.convertToBaseUnit(value);
    }

    public String getMeasurementType() {
        return unit.getMeasurementType();
    }

}
