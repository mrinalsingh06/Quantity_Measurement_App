package bridgelabz_wipro_UC8;
// uc-1
public class Quantity_Measurement_App {

    public static boolean demonstrateLengthEquality(Length length1, Length length2){
        return length1.equals(length2);
    }

    public static boolean demonstrateLengthComparison(
            Length length1,
            Length length2){
        return demonstrateLengthEquality(length1, length2);
    }

    public static Length demonstrateLengthConversion(
            double value,
            LengthUnit fromUnit,
            LengthUnit toUnit)
    {
        Length length = new Length(value, fromUnit);
        return length.convertTo(toUnit);
    }

    public static Length demonstrateLengthConversion(
            Length length,
            LengthUnit toUnit){
        return length.convertTo(toUnit);
    }

    public static Length demonstrateLengthAddition(Length length1,
                                                   Length length2,
                                                   LengthUnit targetUnit){
        return length1.add(length2, targetUnit);
    }

    public static void main(String[] args) {

        System.out.println(
                demonstrateLengthConversion(1.0, LengthUnit.FEET,
                        LengthUnit.INCHES)
        );

        System.out.println(demonstrateLengthAddition(
                new Length(1.0, LengthUnit.FEET),
                new Length(12.0, LengthUnit.INCHES),
                LengthUnit.FEET
        ));

        System.out.println(demonstrateLengthEquality(
                new Length(36.0, LengthUnit.INCHES),
                new Length(1.0, LengthUnit.YARDS)
        ));

        System.out.println(demonstrateLengthAddition(
                new Length(1.0, LengthUnit.YARDS),
                new Length(3.0, LengthUnit.FEET),
                LengthUnit.YARDS
        ));

        System.out.println(demonstrateLengthConversion(
                new Length(2.54, LengthUnit.CENTIMETERS),
                LengthUnit.INCHES
        ));

        System.out.println(demonstrateLengthAddition(
                new Length(5.0, LengthUnit.FEET),
                new Length(0.0, LengthUnit.INCHES),
                LengthUnit.FEET
        ));

        System.out.println(LengthUnit.FEET.convertToBaseUnit(12.0));

        System.out.println(LengthUnit.INCHES.convertToBaseUnit(12.0));

//        System.out.println(demonstrateLengthAddition(
//                new Length(1.0, Length.LengthUnit.FEET),
//                new Length(12.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.FEET
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(1.0, Length.LengthUnit.FEET),
//                new Length(12.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.INCHES
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(1.0, Length.LengthUnit.FEET),
//                new Length(12.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.YARDS
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(1.0, Length.LengthUnit.YARDS),
//                new Length(3.0, Length.LengthUnit.FEET),
//                Length.LengthUnit.YARDS
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(36.0, Length.LengthUnit.INCHES),
//                new Length(1.0, Length.LengthUnit.YARDS),
//                Length.LengthUnit.FEET
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(2.54, Length.LengthUnit.CENTIMETERS),
//                new Length(1.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.CENTIMETERS
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(5.0, Length.LengthUnit.FEET),
//                new Length(0.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.YARDS
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(5.0, Length.LengthUnit.FEET),
//                new Length(-2.0, Length.LengthUnit.FEET),
//                Length.LengthUnit.INCHES
//        ));

//        System.out.println(demonstrateLengthAddition(
//                new Length(12.0, Length.LengthUnit.INCHES),
//                new Length(1.0, Length.LengthUnit.FEET)
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(1.0, Length.LengthUnit.YARDS),
//                new Length(3.0, Length.LengthUnit.FEET)
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(36.0, Length.LengthUnit.INCHES),
//                new Length(1.0, Length.LengthUnit.YARDS)
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(2.54, Length.LengthUnit.CENTIMETERS),
//                new Length(1.0, Length.LengthUnit.INCHES)
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(5.0, Length.LengthUnit.FEET),
//                new Length(0.0, Length.LengthUnit.INCHES)
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(5.0, Length.LengthUnit.FEET),
//                new Length(-2.0, Length.LengthUnit.FEET)
//        ));


    }
}
