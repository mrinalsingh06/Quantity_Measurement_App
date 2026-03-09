package bridgelabz_wipro_UC5;
// uc-1
public class Quantity_Measurement_App {

    public static boolean demonstrateLengthEquality(Length length1, Length length2){
        return length1.equals(length2);
    }

    public static boolean demonstrateLengthComparison(
            Length length1, Length length2){
        return length1.equals(length2);
    }

    public static Length demonstrateLengthConversion(
            double value,
            Length.LengthUnit fromUnit,
            Length.LengthUnit toUnit)
    {
        Length length = new Length(value, fromUnit);
        return length.convertTo(toUnit);
    }

    public static Length demonstrateLengthConversion(
            Length length,
            Length.LengthUnit toUnit){
        return length.convertTo(toUnit);
    }

    public static void main(String[] args) {
        System.out.println("Input: convert(1.0, FEET, Inches) -> Output "
        + demonstrateLengthConversion(1.0,
                Length.LengthUnit.FEET,
                Length.LengthUnit.INCHES).getValue());

        System.out.println("Input: convert(3.0, YARDS, FEET) -> Output " +
                demonstrateLengthConversion(3.0,
                        Length.LengthUnit.YARDS,
                        Length.LengthUnit.FEET).getValue());

        System.out.println("Input: convert(36.0, INCHES, YARDS) -> Output " +
                demonstrateLengthConversion(36.0,
                        Length.LengthUnit.INCHES,
                        Length.LengthUnit.YARDS).getValue());

        System.out.println("Input: convert(1.0, CENTIMETERS, INCHES) -> Output " +
                demonstrateLengthConversion(1.0,
                        Length.LengthUnit.CENTIMETERS,
                        Length.LengthUnit.INCHES).getValue());

        System.out.println("Input: convert(0.0, FEET, INCHES) -> Output " +
                demonstrateLengthConversion(0.0,
                        Length.LengthUnit.FEET,
                        Length.LengthUnit.INCHES).getValue());
    }
}
