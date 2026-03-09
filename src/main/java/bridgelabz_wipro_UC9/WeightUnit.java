package bridgelabz_wipro_UC9;

public enum WeightUnit {

    MILLIGRAM(0.001),
    GRAM(1.0),
    KILOGRAM(1000.0),
    POUND(453.592);

    private final double conversionFactor;

    WeightUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public double getConversionFactor(){
        return conversionFactor;
    }

//    public double convertToBaseUnit(double value){
//        return Math.round(value*conversionFactor*100.0)/100.0;
//    }

    public double convertFromBaseUnit(double baseValue){
        return Math.round((baseValue/conversionFactor)*100.0)/100.0;
    }
}
