package bridgelabz_wipro_UC13;

public enum LengthUnit implements IMeasurable {
    INCHES(1.0),
    FEET(12.0);
    private final double conversionFactor;
    LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }
    @Override
    public double toBaseUnit(double value) {
        return value * conversionFactor;
    }
    @Override
    public double fromBaseUnit(double baseValue) {
        return baseValue / conversionFactor;
    }
    @Override
    public Class<?> getMeasurementType() {
        return LengthUnit.class;
    }
    }
