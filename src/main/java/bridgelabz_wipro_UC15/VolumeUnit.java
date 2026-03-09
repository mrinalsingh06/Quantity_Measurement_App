package bridgelabz_wipro_UC15;

public enum VolumeUnit implements IMeasurable {

    MILLILITRE(1.0),
    LITRE(1000.0);

    private final double conversionFactor;

    VolumeUnit(double conversionFactor) {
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
        return VolumeUnit.class;
    }

    @Override
    public String getUnitName() {
        return "";
    }
}
