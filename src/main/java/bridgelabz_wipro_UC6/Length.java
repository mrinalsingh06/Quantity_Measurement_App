package bridgelabz_wipro_UC6;
import static java.lang.Math.round;


// In this class we store values in different units but compare them corretly
public class Length {

    // instance variable
    private double value;
    private LengthUnit unit;

    // enum is used instead of String or int, provide fixed and predefined values, type safe
    public enum LengthUnit {

        // 1 ft=12 inch
        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),
        CENTIMETERS(0.393701);

        private final double conversionFactor;

        // enum constant stores extra data so here it stores conversion factor
        // enum constructor runs once per constant
        LengthUnit(double conversionFactor){
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }
    
    // fail fast for null unit test unless null will cause null pointerexp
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

    // Convert any unit to base unit so here it is doing Length to base unit(inches)
    private double convertToBaseUnit(){
        return round(value*unit.getConversionFactor());
    }

    // Compare two length objects
    // converts both objects to base unit, compares numeric values and return true if equal
    // Double.compare() is safe for floating point values
    public boolean compare(Length thatLength){
        return Double.compare(
                this.convertToBaseUnit(),
                thatLength.convertToBaseUnit())==0;
    }

    // to compare object reference, value based equality
    @Override
    public boolean equals(Object obj){

        // checks if both reference point to same obj
        if (this == obj)
            return true;

        // for null and class check
        // getClass() prevents equality issues with subclasses
        if (obj == null || getClass() != obj.getClass())
            return false;

        // type casting, confirmed class match and get access to Length methods
        Length length = (Length) obj;
        return compare(length);

    }

    public Length convertTo(LengthUnit targetUnit){
        if (targetUnit == null) {
        throw new IllegalArgumentException("Target unit cannot be null");
        }
        double baseValue = convertToBaseUnit();
        double convertedValue = 
                convertFromBaseToTargetUnit(baseValue, targetUnit);
        return new
                Length(round(convertedValue), targetUnit);
        }

    private double convertFromBaseToTargetUnit(double lengthInInches, LengthUnit targetUnit) {
        return lengthInInches/targetUnit.getConversionFactor();
    }

    public Length add(Length thatLength){
        if (thatLength==null){
            throw new IllegalArgumentException("Length cannot be null");
        }

        double sumInInches = this.convertToBaseUnit() +
                thatLength.convertToBaseUnit();

        double resultValue = convertFromBaseToTargetUnit(sumInInches, this.unit);

        return new Length(round(resultValue), this.unit);
    }

    @Override
    public String toString(){
        return String.format("%.2f%s", value, unit);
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
