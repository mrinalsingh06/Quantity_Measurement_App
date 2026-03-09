package bridgelabz_wipro_UC13;

public class QuantityMeasurementApp {

    public static void main(String[] args) {
        System.out.println("Example Output of running the App\n");
        System.out.println("Addition Operations (Behavior Unchanged from UC12):");
        Quantity<LengthUnit> q1 =
                new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 =
                new Quantity<>(12.0, LengthUnit.INCHES);
        System.out.println("• Input: new Quantity<>(1.0, FEET).add(new Quantity<>(12.0, INCHES))");
        System.out.println("  → Output: " + q1.add(q2));
        System.out.println();
        Quantity<WeightUnit> q3 =
                new Quantity<>(10.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> q4 =
                new Quantity<>(5000.0, WeightUnit.GRAM);
        System.out.println("• Input: new Quantity<>(10.0, KILOGRAM).add(new Quantity<>(5000.0, GRAM), GRAM)");
        System.out.println("  → Output: " + q3.add(q4, WeightUnit.GRAM));
        System.out.println("  → Internal: Calls performBaseArithmetic(other, ADD) after validation");
        System.out.println();

        System.out.println("Subtraction Operations (Behavior Unchanged from UC12):");
        Quantity<LengthUnit> q5 =
                new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q6 =
                new Quantity<>(6.0, LengthUnit.INCHES);
        System.out.println("• Input: new Quantity<>(10.0, FEET).subtract(new Quantity<>(6.0, INCHES))");
        System.out.println("  → Output: " + q5.subtract(q6));
        System.out.println();
        Quantity<VolumeUnit> q7 =
                new Quantity<>(5.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> q8 =
                new Quantity<>(2.0, VolumeUnit.LITRE);
        System.out.println("• Input: new Quantity<>(5.0, LITRE).subtract(new Quantity<>(2.0, LITRE), MILLILITRE)");
        System.out.println("  → Output: " + q7.subtract(q8, VolumeUnit.MILLILITRE));
        System.out.println("  → Internal: Calls performBaseArithmetic(other, SUBTRACT) after validation");
        System.out.println();

        System.out.println("Division Operations (Behavior Unchanged from UC12):");
        Quantity<LengthUnit> q9 =
                new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q10 =
                new Quantity<>(2.0, LengthUnit.FEET);
        System.out.println("• Input: new Quantity<>(10.0, FEET).divide(new Quantity<>(2.0, FEET))");
        System.out.println("  → Output: " + q9.divide(q10));
        System.out.println();
        Quantity<LengthUnit> q11 =
                new Quantity<>(24.0, LengthUnit.INCHES);
        Quantity<LengthUnit> q12 =
                new Quantity<>(2.0, LengthUnit.FEET);
        System.out.println("• Input: new Quantity<>(24.0, INCHES).divide(new Quantity<>(2.0, FEET))");
        System.out.println("  → Output: " + q11.divide(q12));
        System.out.println("  → Internal: Calls performBaseArithmetic(other, DIVIDE) and returns scalar");
        System.out.println();

        System.out.println("Error cases same in all operations):");
        try {
            new Quantity<>(10.0, LengthUnit.FEET).add(null);
        } catch (Exception e) {
            System.out.println("• Input: new Quantity<>(10.0, FEET).add(null)");
            System.out.println("  → Throws " + e.getClass().getSimpleName());
        }
        try {
            new Quantity(10.0, LengthUnit.FEET)
                    .subtract(new Quantity(5.0, WeightUnit.KILOGRAM));
        } catch (Exception e) {
            System.out.println("• Input: new Quantity<>(10.0, FEET).subtract(new Quantity<>(5.0, KILOGRAM))");
            System.out.println("  → Throws " + e.getClass().getSimpleName() + " for cross-category");
        }
        try {
            new Quantity<>(10.0, LengthUnit.FEET)
                    .divide(new Quantity<>(0.0, LengthUnit.FEET));
        } catch (Exception e) {
            System.out.println("• Input: new Quantity<>(10.0, FEET).divide(new Quantity<>(0.0, FEET))");
            System.out.println("  → Throws " + e.getClass().getSimpleName() + " for division by zero");
        }

    }
}
