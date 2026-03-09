package UC15;

import java.io.Serializable;

public class QuantityMeasurementEntity implements Serializable {

    private long id;
    private double value;
    private String unit;
    private String measurementType;

    public QuantityMeasurementEntity() {}

    public QuantityMeasurementEntity(long id, double value, String unit, String measurementType) {
        this.id = id;
        this.value = value;
        this.unit = unit;
        this.measurementType = measurementType;
    }

    public long getId() {
        return id;
    }

    public double getValue() {
        return value;
    }

    public String getUnit() {
        return unit;
    }

    public String getMeasurementType() {
        return measurementType;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setMeasurementType(String measurementType) {
        this.measurementType = measurementType;
    }
}
