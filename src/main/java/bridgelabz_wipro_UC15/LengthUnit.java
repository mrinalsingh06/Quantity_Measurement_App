package bridgelabz_wipro_UC15;

public enum LengthUnit implements IMeasurable {

    INCHES(1.0),
    FEET(12.0);

    private final double conversionFactor;

    LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    @Override
    public double convertToBaseUnit(double value) {
        return 0;
    }

    @Override
    public double convertFromBaseUnit(double baseValue) {
        return 0;
    }

    @Override
    public Class<?> getMeasurementType() {
        return LengthUnit.class;
    }

    @Override
    public String getUnitName() {
        return "";
    }
}
