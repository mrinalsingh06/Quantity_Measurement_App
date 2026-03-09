package bridgelabz_wipro_UC15;

public enum TemperatureUnit implements IMeasurable {

    CELSIUS,
    FAHRENHEIT,
    KELVIN;

    @Override
    public double convertToBaseUnit(double value) {
        // Base unit = Kelvin
        switch (this) {
            case CELSIUS:
                return value + 273.15;
            case FAHRENHEIT:
                return (value - 32) * 5 / 9 + 273.15;
            case KELVIN:
                return value;
            default:
                throw new IllegalStateException();
        }
    }

    @Override
    public double convertFromBaseUnit(double baseValue) {
        switch (this) {
            case CELSIUS:
                return baseValue - 273.15;
            case FAHRENHEIT:
                return (baseValue - 273.15) * 9 / 5 + 32;
            case KELVIN:
                return baseValue;
            default:
                throw new IllegalStateException();
        }
    }

    @Override
    public Class<?> getMeasurementType() {
        return TemperatureUnit.class;
    }

    @Override
    public String getUnitName() {
        return this.name();
    }

    // Temperature does NOT support arithmetic
    @Override
    public boolean supportsAddition() {
        return false;
    }
    @Override
    public boolean supportsSubtraction() {
        return false;
    }
    @Override
    public boolean supportsDivision() {
        return false;
    }
}
