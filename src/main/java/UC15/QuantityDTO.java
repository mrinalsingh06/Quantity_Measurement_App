package UC15;

public class QuantityDTO {

    private double value;
    private IMeasurable unit;
    private String measurementType;

    public QuantityDTO() {
    }

    public QuantityDTO(double value, IMeasurable unit) {
        this.value = value;
        this.unit = unit;
        this.measurementType = unit.getMeasurementType();
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public IMeasurable getUnit() {
        return unit;
    }

    public void setUnit(IMeasurable unit) {
        this.unit = unit;
        this.measurementType = unit.getMeasurementType();
    }

    public String getMeasurementType() {
        return measurementType;
    }

    public void setMeasurementType(String measurementType) {
        this.measurementType = measurementType;
    }

    @Override
    public String toString() {
        return "QuantityDTO{" +
                "value=" + value +
                ", unit=" + unit.getUnitName() +
                ", measurementType='" + measurementType + '\'' +
                '}';
    }

    // ------------------------------------------------
    // LENGTH ENUM
    // ------------------------------------------------

    public enum LengthUnit implements IMeasurable {

        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),
        CENTIMETERS(0.393701);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        @Override
        public double getConversionFactor() {
            return conversionFactor;
        }

        @Override
        public double convertToBaseUnit(double value) {
            return round(value * conversionFactor);
        }

        @Override
        public double convertFromBaseUnit(double baseValue) {
            return round(baseValue / conversionFactor);
        }

        @Override
        public String getUnitName() {
            return this.name();
        }

        @Override
        public String getMeasurementType() {
            return "LENGTH";
        }

        private double round(double value) {
            return Math.round(value * 100.0) / 100.0;
        }
    }

    // ------------------------------------------------
    // WEIGHT ENUM
    // ------------------------------------------------

    public enum WeightUnit implements IMeasurable {

        MILLIGRAM(0.001),
        GRAM(1.0),
        KILOGRAM(1000.0),
        POUND(453.592),
        TONNE(1_000_000.0);

        private final double conversionFactor;

        WeightUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        @Override
        public double getConversionFactor() {
            return conversionFactor;
        }

        @Override
        public double convertToBaseUnit(double value) {
            return round(value * conversionFactor);
        }

        @Override
        public double convertFromBaseUnit(double baseValue) {
            return round(baseValue / conversionFactor);
        }

        @Override
        public String getUnitName() {
            return this.name();
        }

        @Override
        public String getMeasurementType() {
            return "WEIGHT";
        }

        private double round(double value) {
            return Math.round(value * 100.0) / 100.0;
        }
    }

    // ------------------------------------------------
    // VOLUME ENUM
    // ------------------------------------------------

    public enum VolumeUnit implements IMeasurable {

        LITER(1.0),
        MILLILITER(0.001),
        GALLON(3.78541);

        private final double conversionFactor;

        VolumeUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        @Override
        public double getConversionFactor() {
            return conversionFactor;
        }

        @Override
        public double convertToBaseUnit(double value) {
            return round(value * conversionFactor);
        }

        @Override
        public double convertFromBaseUnit(double baseValue) {
            return round(baseValue / conversionFactor);
        }

        @Override
        public String getUnitName() {
            return this.name();
        }

        @Override
        public String getMeasurementType() {
            return "VOLUME";
        }

        private double round(double value) {
            return Math.round(value * 100.0) / 100.0;
        }
    }

    // ------------------------------------------------
    // TEMPERATURE ENUM
    // ------------------------------------------------

    public enum TemperatureUnit implements IMeasurable {

        CELSIUS,
        FAHRENHEIT,
        KELVIN;

        @Override
        public double getConversionFactor() {
            return 1;
        }

        @Override
        public double convertToBaseUnit(double value) {
            return value;
        }

        @Override
        public double convertFromBaseUnit(double baseValue) {
            return baseValue;
        }

        @Override
        public String getUnitName() {
            return this.name();
        }

        @Override
        public String getMeasurementType() {
            return "TEMPERATURE";
        }
    }

}
