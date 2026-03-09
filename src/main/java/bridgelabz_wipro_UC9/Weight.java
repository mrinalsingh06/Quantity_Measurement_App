package bridgelabz_wipro_UC9;

public class Weight {

    private double value;
    private WeightUnit unit;

    private static double EPSILON = 1e-6;

    public Weight(double value, WeightUnit unit){
        if (!Double.isFinite(value)){
            throw new
                    IllegalArgumentException("Value must finite number");
        }
        if (unit == null){
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    public double getValue(){
        return value;
    }

    public WeightUnit getUnit(){
        return unit;
    }

    @Override
    public boolean equals(Object obj){

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Weight other = (Weight) obj;
        return compare(other);
    }

    public Weight convertTo(WeightUnit targetUnit){

        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        double baseValue =
                convertToBaseUnit();
        double converted =
                Math.round(convertFromBaseToTargetUnit(baseValue, targetUnit)*100.0)/100.0;
        return new
                Weight(converted, targetUnit);
    }

    public Weight add(Weight other){
        return add(other, this.unit);
    }

    public Weight add(Weight thatWeight, WeightUnit targetUnit){

        if (thatWeight == null) {
            throw new IllegalArgumentException("Target Unit cannot be null");
        }

        return addAndConvert(thatWeight, targetUnit);

    }

    private double convertToBaseUnit(){
        return Math.round(value*unit.getConversionFactor()*100.0)/100.0;
    }

    private double convertFromBaseToTargetUnit(double baseValue,
                                               WeightUnit targetUnit) {
        return baseValue/targetUnit.getConversionFactor();
    }

    public boolean compare(Weight thatWeight){
        return Math.abs(this.
                convertToBaseUnit()-thatWeight.convertToBaseUnit())<EPSILON;
    }

    private Weight addAndConvert(Weight thatWeight, WeightUnit targetUnit){
        double baseSum = this.convertToBaseUnit() +
                thatWeight.convertToBaseUnit();
        double converted =
                convertFromBaseToTargetUnit(baseSum, targetUnit);
        return new
                Weight(converted, targetUnit);
    }


    @Override
    public String toString(){
        return
                value + ", " + unit + ")";
    }


}
