package bridgelabz_wipro_UC15;

public enum WeightUnit implements IMeasurable {

    GRAM(1.0),
    KILOGRAM(1000.0);

    private final double conversionFactor;

    WeightUnit(double conversionFactor) {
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
        return WeightUnit.class;
    }

    @Override
    public String getUnitName() {
        return "";
    }
}
