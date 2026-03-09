package bridgelabz_wipro_UC11;

import static java.lang.Math.round;

public enum LengthUnit implements IMeasurable {

    FEET(12.0),
    INCHES(1.0),
    YARDS(36.0),
    CENTIMETERS(0.393701)
    ;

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
        return round(value*conversionFactor);
    }

    @Override
    public double convertFromBaseUnit(double baseValue) {
        return round(baseValue/conversionFactor);
    }

    @Override
    public String getUnitName() {
        return this.name();
    }

    private double round(double value){
        return Math.round(value*100.0)/100.0;
    }

    public static void main(String[] args) {
        System.out.println("1 Foot in inches = " + FEET.convertToBaseUnit(1));
    }
}
