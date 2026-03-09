package bridgelabz_wipro_UC9;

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

    // for weight from UC9

    public static boolean demonstrateWeightEquality(Weight w1, Weight w2){
        return w1.equals(w2);
    }

    public static boolean demonstrateWeightComparison(
            double value1, WeightUnit unit1, double value2, WeightUnit unit2){

        Weight w1 = new Weight(value1, unit1);
        Weight w2 = new Weight(value2, unit2);
        return w1.equals(w2);
    }

    public static Weight demonstrateWeightConversion(
            double value, WeightUnit fromUnit,
            WeightUnit toUnit){
        Weight weight = new Weight(value, fromUnit);
        return weight.convertTo(toUnit);
    }

    public static Weight demonstrateWeightConversion(
            Weight weight, WeightUnit toUnit){
        return weight.convertTo(toUnit);
    }

    public static Weight demonstrateWeightAddition(
            Weight w1, Weight w2){
        return w1.add(w2);
    }

    public static Weight demonstrateWeightAddition(
            Weight w1, Weight w2, WeightUnit targetUnit){
        return w1.add(w2, targetUnit);
    }

    public static void main(String[] args) {

//        System.out.println(
//                demonstrateLengthConversion(1.0, LengthUnit.FEET,
//                        LengthUnit.INCHES)
//        );
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(1.0, LengthUnit.FEET),
//                new Length(12.0, LengthUnit.INCHES),
//                LengthUnit.FEET
//        ));
//
//        System.out.println(demonstrateLengthEquality(
//                new Length(36.0, LengthUnit.INCHES),
//                new Length(1.0, LengthUnit.YARDS)
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(1.0, LengthUnit.YARDS),
//                new Length(3.0, LengthUnit.FEET),
//                LengthUnit.YARDS
//        ));
//
//        System.out.println(demonstrateLengthConversion(
//                new Length(2.54, LengthUnit.CENTIMETERS),
//                LengthUnit.INCHES
//        ));
//
//        System.out.println(demonstrateLengthAddition(
//                new Length(5.0, LengthUnit.FEET),
//                new Length(0.0, LengthUnit.INCHES),
//                LengthUnit.FEET
//        ));
//
//        System.out.println(LengthUnit.FEET.convertToBaseUnit(12.0));
//
//        System.out.println(LengthUnit.INCHES.convertToBaseUnit(12.0));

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


        System.out.println("Example Output of running the App\n");
   /* =========================
      Equality Comparisons
    ========================= */
        System.out.println("Equality Comparisons:");
        System.out.println("Input: Quantity(1.0, KILOGRAM).equals(Quantity(1.0, KILOGRAM))  -> Output: " +
                new Weight(1.0, WeightUnit.KILOGRAM)
                        .equals(new Weight(1.0, WeightUnit.KILOGRAM)));
        System.out.println("Input: Quantity(1.0, KILOGRAM).equals(Quantity(1000.0, GRAM))  -> Output: " +
                new Weight(1.0, WeightUnit.KILOGRAM)
                        .equals(new Weight(1000.0, WeightUnit.GRAM)));
        System.out.println("Input: Quantity(2.0, POUND).equals(Quantity(2.0, POUND))  -> Output: " +
                new Weight(2.0, WeightUnit.POUND)
                        .equals(new Weight(2.0, WeightUnit.POUND)));
        System.out.println("Input: Quantity(1.0, KILOGRAM).equals(Quantity(2.20462, POUND))  -> Output: " +
                new Weight(1.0, WeightUnit.KILOGRAM)
                        .equals(new Weight(2.20462, WeightUnit.POUND)));
        System.out.println("Input: Quantity(500.0, GRAM).equals(Quantity(0.5, KILOGRAM))  -> Output: " +
                new Weight(500.0, WeightUnit.GRAM)
                        .equals(new Weight(0.5, WeightUnit.KILOGRAM)));
        System.out.println("Input: Quantity(1.0, POUND).equals(Quantity(453.592, GRAM))  -> Output: " +
                new Weight(1.0, WeightUnit.POUND)
                        .equals(new Weight(453.592, WeightUnit.GRAM)));

   /* =========================
      Unit Conversions
    ========================= */
        System.out.println("\nUnit Conversions:");
        System.out.println("Input: Quantity(1.0, KILOGRAM).convertTo(GRAM)  -> Output: " +
                new Weight(1.0, WeightUnit.KILOGRAM)
                        .convertTo(WeightUnit.GRAM));
        System.out.println("Input: Quantity(2.0, POUND).convertTo(KILOGRAM)  -> Output: " +
                new Weight(2.0, WeightUnit.POUND)
                        .convertTo(WeightUnit.KILOGRAM));
        System.out.println("Input: Quantity(500.0, GRAM).convertTo(POUND)  -> Output: " +
                new Weight(500.0, WeightUnit.GRAM)
                        .convertTo(WeightUnit.POUND));
        System.out.println("Input: Quantity(0.0, KILOGRAM).convertTo(GRAM)  -> Output: " +
                new Weight(0.0, WeightUnit.KILOGRAM)
                        .convertTo(WeightUnit.GRAM));

   /* =========================
      Addition – Implicit Target Unit
    ========================= */
        System.out.println("\nAddition Operations (Implicit Target Unit):");
        System.out.println("Input: Quantity(1.0, KILOGRAM).add(Quantity(2.0, KILOGRAM))  -> Output: " +
                new Weight(1.0, WeightUnit.KILOGRAM)
                        .add(new Weight(2.0, WeightUnit.KILOGRAM)));
        System.out.println("Input: Quantity(1.0, KILOGRAM).add(Quantity(1000.0, GRAM))  -> Output: " +
                new Weight(1.0, WeightUnit.KILOGRAM)
                        .add(new Weight(1000.0, WeightUnit.GRAM)));
        System.out.println("Input: Quantity(500.0, GRAM).add(Quantity(0.5, KILOGRAM))  -> Output: " +
                new Weight(500.0, WeightUnit.GRAM)
                        .add(new Weight(0.5, WeightUnit.KILOGRAM)));

   /* =========================
      Addition – Explicit Target Unit
    ========================= */
        System.out.println("\nAddition Operations (Explicit Target Unit):");
        System.out.println("Input: Quantity(1.0, KILOGRAM).add(Quantity(1000.0, GRAM), GRAM)  -> Output: " +
                new Weight(1.0, WeightUnit.KILOGRAM)
                        .add(new Weight(1000.0, WeightUnit.GRAM), WeightUnit.GRAM));
        System.out.println("Input: Quantity(1.0, POUND).add(Quantity(453.592, GRAM), POUND)  -> Output: " +
                new Weight(1.0, WeightUnit.POUND)
                        .add(new Weight(453.592, WeightUnit.GRAM), WeightUnit.POUND));
        System.out.println("Input: Quantity(2.0, KILOGRAM).add(Quantity(4.0, POUND), KILOGRAM)  -> Output: " +
                new Weight(2.0, WeightUnit.KILOGRAM)
                        .add(new Weight(4.0, WeightUnit.POUND), WeightUnit.KILOGRAM));

   /* =========================
      Category Incompatibility
    ========================= */
        System.out.println("\nCategory Incompatibility:");
        System.out.println("Input: Quantity(1.0, KILOGRAM).equals(Quantity(1.0, FOOT))  -> Output: " +
                new Weight(1.0, WeightUnit.KILOGRAM)
                        .equals(new Length(1.0, LengthUnit.FEET)));

    }
}
