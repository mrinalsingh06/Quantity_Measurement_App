package bridgelabz_wipro_UC8;

import static java.lang.Math.round;


public class Length {

    private double value;
    private LengthUnit unit;

    public Length(double value, LengthUnit unit){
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

    @Override
    public boolean equals(Object obj){

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Length length = (Length) obj;
        return compare(length);

    }

    private double convertToBaseUnit(){
        return unit.convertToBaseUnit(value);
    }

    private double convertFromBaseToTargetUnit(double baseValue,
                                               LengthUnit targetUnit) {
        return targetUnit.convertFromBaseUnit(baseValue);
    }

    public boolean compare(Length thatLength){
        return Double.compare(
                this.convertToBaseUnit(),
                thatLength.convertToBaseUnit())==0;
    }

    public Length convertTo(LengthUnit targetUnit){

        if (targetUnit == null) {
        throw new IllegalArgumentException("Target unit cannot be null");
        }

        double baseValue = convertToBaseUnit();
        double convertedValue = 
                convertFromBaseToTargetUnit(baseValue, targetUnit);
        return new
                Length(round(convertedValue, targetUnit), targetUnit);
        }

    public Length add(Length thatLength){
        return add(thatLength, this.unit);
    }

    public Length add(Length thatLength, LengthUnit targetUnit){

        if (thatLength == null) {
            throw new IllegalArgumentException("Target Unit cannot be null");
        }

        double baseSum = this.convertToBaseUnit() + thatLength.convertToBaseUnit();

        double converted = convertFromBaseToTargetUnit(baseSum, targetUnit);

        return new Length(converted, targetUnit);

    }

    private Length addAndConvert(Length length, LengthUnit targetUnit){
        double sunInInches = this.convertToBaseUnit() +
                length.convertToBaseUnit();
        double converted =
                convertFromBaseToTargetUnit(sunInInches, targetUnit);
        return new
                Length(round(converted, targetUnit), targetUnit);
    }

    private double round(double value, LengthUnit unit){
        int precision = (unit == LengthUnit.YARDS) ? 3 : 2;
        double factor = Math.pow(10, precision);
        return Math.round(value*factor)/factor;
    }

    @Override
    public String toString(){
        return
                 value + ", " + unit + ")";
        }

        public double getValue(){
        return value;
        }

    public static void main(String[] args) {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        System.out.println(length1.add(length2));

    }
}
