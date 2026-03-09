package bridgelabz_wipro_UC11;

import static java.lang.Math.round;

public enum WeightUnit implements IMeasurable {
    MILLIGRAM(0.001),
    GRAM(1.0),
    KILOGRAM(1000.0),
    POUND(453.592),
    TONNE(1000000.0)
    ;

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
        System.out.println("1 Kilogram in grams = " + KILOGRAM.convertToBaseUnit(1));
    }
}
