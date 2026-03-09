package bridgelabz_wipro_UC11;

import static java.lang.Math.round;

public enum VolumeUnit implements IMeasurable {
    LITER(1.0),
    MILLILITER(0.001),
    GALLON(3.78541)
    ;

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
        return (value*conversionFactor);
    }

    @Override
    public double convertFromBaseUnit(double baseValue) {
        return (baseValue/conversionFactor);
    }

    @Override
    public String getUnitName() {
        return this.name();
    }

//    private double round(double value){
//        return Math.round(value*100.00)/100.00;
//    }
}
