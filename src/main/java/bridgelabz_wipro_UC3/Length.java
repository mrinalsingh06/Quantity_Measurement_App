package bridgelabz_wipro_UC3;

import java.util.Objects;


// In this class we store values in different units but compare them corretly
public class Length {

    // instance variable
    private double value;
    private LengthUnit unit;

    // enum is used instead of String or int, provide fixed and predefined values, type safe
    //
    public enum LengthUnit {

        // 1 ft=12 inch
        FEET(12.0),
        INCHES(1.0);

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

    // Constructor
    // fail fast for null unit test unless null will cause null pointerexp
    public Length(double value, LengthUnit unit){
        if (unit == null){
            throw new IllegalArgumentException("Length unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    // Convert any unit to base unit so here it is doing Length to base unit(inches)
    private double convertToBaseUnit(){
        return value * unit.getConversionFactor();
    }

    // Compare two length objects
    // converts both objects to base unit, compares numeric values and return true if equal
    // Double.compare() is safe for floating point values
    public boolean compare(Length thatLength){
        return Double.compare(this.convertToBaseUnit(), thatLength.convertToBaseUnit())==0;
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

        // Convert both values to base unit(inch) also compares numeric values
        return Double.compare(this.convertToBaseUnit(), length.convertToBaseUnit())==0;

    }
}
