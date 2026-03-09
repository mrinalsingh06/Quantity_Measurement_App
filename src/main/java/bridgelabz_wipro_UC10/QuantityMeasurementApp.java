package bridgelabz_wipro_UC10;

public class QuantityMeasurementApp {

    public static <U extends IMeasurable> boolean
    demonstrateEquality(Quantity<U> q1, Quantity<U> q2) {
        return q1.equals(q2);
    }

    public static <U extends IMeasurable> Quantity<U>
    demonstrateConversion(Quantity<U> quantity, U targetUnit) {
        return quantity.convertTo(targetUnit);
    }

    public static <U extends IMeasurable> Quantity<U>
    demonstrateAddition(Quantity<U> q1, Quantity<U> q2) {
        return q1.add(q2);
    }

    public static <U extends IMeasurable> Quantity<U>
    demonstrateAddition(Quantity<U> q1, Quantity<U> q2, U targetUnit) {
        return q1.add(q2, targetUnit);
    }

    public static void main(String[] args) {

        System.out.println();
        // Equality
        Quantity<LengthUnit> l1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> l2 = new Quantity<>(12.0, LengthUnit.INCHES);
        System.out.println("• Input: new Quantity<>(1.0, LengthUnit.FEET).equals(new Quantity<>(12.0, LengthUnit.INCHES)) → Output: "
                + l1.equals(l2));
        // Conversion
        Quantity<LengthUnit> convertedLength =
                demonstrateConversion(l1, LengthUnit.INCHES);
        System.out.println("• Input: new Quantity<>(1.0, LengthUnit.FEET).convertTo(LengthUnit.INCHES) → Output: "
                + convertedLength);
        // Addition
        Quantity<LengthUnit> sumLength =
                demonstrateAddition(l1, l2, LengthUnit.FEET);
        System.out.println("• Input: new Quantity<>(1.0, LengthUnit.FEET).add(new Quantity<>(12.0, LengthUnit.INCHES), LengthUnit.FEET) → Output: "
                + sumLength);
        System.out.println();
        Quantity<WeightUnit> w1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(1000.0, WeightUnit.GRAM);
        // Equality
        System.out.println("• Input: new Quantity<>(1.0, WeightUnit.KILOGRAM).equals(new Quantity<>(1000.0, WeightUnit.GRAM)) → Output: "
                + w1.equals(w2));
        // Conversion
        Quantity<WeightUnit> convertedWeight =
                demonstrateConversion(w1, WeightUnit.GRAM);
        System.out.println("• Input: new Quantity<>(1.0, WeightUnit.KILOGRAM).convertTo(WeightUnit.GRAM) → Output: "
                + convertedWeight);
        // Addition
        Quantity<WeightUnit> sumWeight =
                demonstrateAddition(w1, w2, WeightUnit.KILOGRAM);
        System.out.println("• Input: new Quantity<>(1.0, WeightUnit.KILOGRAM).add(new Quantity<>(1000.0, WeightUnit.GRAM), WeightUnit.KILOGRAM) → Output: "
                + sumWeight);
        System.out.println();
        Quantity<LengthUnit> length = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<WeightUnit> weight = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        System.out.println("• Input: new Quantity<>(1.0, LengthUnit.FEET).equals(new Quantity<>(1.0, WeightUnit.KILOGRAM)) → Output: "
                + length.equals(weight));
        System.out.println("• Input: demonstrateEquality(Quantity<LengthUnit>, Quantity<WeightUnit>) → Compiler error (type mismatch)");
        System.out.println();
        System.out.println("• Input: demonstrateEquality(q1, q2) where both are Quantity<LengthUnit> → Output: Unified handling");
        System.out.println("• Input: demonstrateEquality(w1, w2) where both are Quantity<WeightUnit> → Output: Unified handling");
    }
}
