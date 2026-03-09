package bridgelabz_wipro_UC13;

public enum VolumeUnit implements IMeasurable {
    MILLILITRE(1.0),
    LITRE(1000.0);
    private final double conversionFactor;
    VolumeUnit(double conversionFactor) {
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
        return VolumeUnit.class;
    }
}
