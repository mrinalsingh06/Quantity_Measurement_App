package bridgelabz_wipro_UC9;
public enum LengthUnit {

    // 1 ft=12 inch
    FEET(12.0),
    INCHES(1.0),
    YARDS(36.0),
    CENTIMETERS(0.393701);

    private final double conversionFactor;

    LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }
    public double getConversionFactor(){
        return conversionFactor;
    }

    public double convertToBaseUnit(double value) {
        return round(value * conversionFactor);
    }

    public double convertFromBaseUnit(double baseValue){
        return round(baseValue/conversionFactor);
    }

    private double round(double value){
        return Math.round(value * 1000.00)/1000.00;
    }
}
