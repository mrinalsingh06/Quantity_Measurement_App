import bridgelabz_wipro_UC12.LengthUnit;
import bridgelabz_wipro_UC12.Quantity;
import bridgelabz_wipro_UC12.VolumeUnit;
import bridgelabz_wipro_UC12.WeightUnit;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuantityMeasurementAppTest_UC12 {

    private static final double DELTA = 0.0001;

    // --------------------------------------------------
    // 1–19 SUBTRACTION TESTS
    // --------------------------------------------------
    @Test
    public void testSubtraction_SameUnit_FeetMinusFeet() {
        assertEquals(new Quantity<>(5.0, LengthUnit.FEET),
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(5.0, LengthUnit.FEET)));
    }

    @Test
    public void testSubtraction_SameUnit_LitreMinusLitre() {
        assertEquals(new Quantity<>(7.0, VolumeUnit.LITER),
                new Quantity<>(10.0, VolumeUnit.LITER)
                        .subtract(new Quantity<>(3.0, VolumeUnit.LITER)));
    }

    @Test
    public void testSubtraction_CrossUnit_FeetMinusInches() {
        assertEquals(new Quantity<>(9.5, LengthUnit.FEET),
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(6.0, LengthUnit.INCHES)));
    }

    @Test
    public void testSubtraction_CrossUnit_InchesMinusFeet() {
        assertEquals(new Quantity<>(60.0, LengthUnit.INCHES),
                new Quantity<>(120.0, LengthUnit.INCHES)
                        .subtract(new Quantity<>(5.0, LengthUnit.FEET)));
    }

    @Test
    public void testSubtraction_ExplicitTargetUnit_Feet() {
        assertEquals(new Quantity<>(9.5, LengthUnit.FEET),
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(6.0, LengthUnit.INCHES), LengthUnit.FEET));
    }

    @Test
    public void testSubtraction_ExplicitTargetUnit_Inches() {
        assertEquals(new Quantity<>(114.0, LengthUnit.INCHES),
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(6.0, LengthUnit.INCHES), LengthUnit.INCHES));
    }

    @Test
    public void testSubtraction_ExplicitTargetUnit_Millilitre() {
        assertEquals(new Quantity<>(3000.0, VolumeUnit.MILLILITER),
                new Quantity<>(5.0, VolumeUnit.LITER)
                        .subtract(new Quantity<>(2.0, VolumeUnit.LITER), VolumeUnit.MILLILITER));
    }

    @Test
    public void testSubtraction_ResultingInNegative() {
        assertEquals(new Quantity<>(-5.0, LengthUnit.FEET),
                new Quantity<>(5.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(10.0, LengthUnit.FEET)));
    }

    @Test
    public void testSubtraction_ResultingInZero() {
        assertEquals(new Quantity<>(0.0, LengthUnit.FEET),
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(120.0, LengthUnit.INCHES)));
    }

    @Test
    public void testSubtraction_WithZeroOperand() {
        assertEquals(new Quantity<>(5.0, LengthUnit.FEET),
                new Quantity<>(5.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(0.0, LengthUnit.INCHES)));
    }

    @Test
    public void testSubtraction_WithNegativeValues() {
        assertEquals(new Quantity<>(7.0, LengthUnit.FEET),
                new Quantity<>(5.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(-2.0, LengthUnit.FEET)));
    }

    @Test
    public void testSubtraction_NonCommutative() {
        Quantity<LengthUnit> a = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> b = new Quantity<>(5.0, LengthUnit.FEET);
        assertNotEquals(a.subtract(b), b.subtract(a));
    }

    @Test
    public void testSubtraction_WithLargeValues() {
        assertEquals(new Quantity<>(5e5, WeightUnit.KILOGRAM),
                new Quantity<>(1e6, WeightUnit.KILOGRAM)
                        .subtract(new Quantity<>(5e5, WeightUnit.KILOGRAM)));
    }

    @Test
    public void testSubtraction_WithSmallValues() {
        assertEquals(new Quantity<>(0.05, LengthUnit.FEET),
                new Quantity<>(0.1, LengthUnit.FEET)
                        .subtract(new Quantity<>(0.05, LengthUnit.FEET)));
    }

    @Test
    public void testSubtraction_NullOperand() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(10.0, LengthUnit.FEET).subtract(null));
    }

    @Test
    public void testSubtraction_NullTargetUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(5.0, LengthUnit.FEET), null));
    }

    @Test
    public void testSubtraction_CrossCategory() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity(10.0, LengthUnit.FEET)
                        .subtract(new Quantity(5.0, WeightUnit.KILOGRAM)));
    }

    @Test
    public void testSubtraction_AllMeasurementCategories() {
        assertEquals(new Quantity<>(5.0, WeightUnit.KILOGRAM),
                new Quantity<>(10.0, WeightUnit.KILOGRAM)
                        .subtract(new Quantity<>(5.0, WeightUnit.KILOGRAM)));
    }

    @Test
    public void testSubtraction_ChainedOperations() {
        assertEquals(new Quantity<>(7.0, LengthUnit.FEET),
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(2.0, LengthUnit.FEET))
                        .subtract(new Quantity<>(1.0, LengthUnit.FEET)));
    }

    // 20–40 DIVISION TESTS
    @Test
    public void testDivision_SameUnit_FeetDividedByFeet() {
        assertEquals(5.0,
                new Quantity<>(10.0, LengthUnit.FEET)
                        .divide(new Quantity<>(2.0, LengthUnit.FEET)), DELTA);
    }

    @Test
    public void testDivision_SameUnit_LitreDividedByLitre() {
        assertEquals(2.0,
                new Quantity<>(10.0, VolumeUnit.LITER)
                        .divide(new Quantity<>(5.0, VolumeUnit.LITER)), DELTA);
    }

    @Test
    public void testDivision_CrossUnit_FeetDividedByInches() {
        assertEquals(1.0,
                new Quantity<>(24.0, LengthUnit.INCHES)
                        .divide(new Quantity<>(2.0, LengthUnit.FEET)), DELTA);
    }

    @Test
    public void testDivision_CrossUnit_KilogramDividedByGram() {
        assertEquals(1.0,
                new Quantity<>(2.0, WeightUnit.KILOGRAM)
                        .divide(new Quantity<>(2000.0, WeightUnit.GRAM)), DELTA);
    }

    @Test
    public void testDivision_RatioGreaterThanOne() {
        assertEquals(5.0,
                new Quantity<>(10.0, LengthUnit.FEET)
                        .divide(new Quantity<>(2.0, LengthUnit.FEET)), DELTA);
    }

    @Test
    public void testDivision_RatioLessThanOne() {
        assertEquals(0.5,
                new Quantity<>(5.0, LengthUnit.FEET)
                        .divide(new Quantity<>(10.0, LengthUnit.FEET)), DELTA);
    }

    @Test
    public void testDivision_RatioEqualToOne() {
        assertEquals(1.0,
                new Quantity<>(10.0, LengthUnit.FEET)
                        .divide(new Quantity<>(10.0, LengthUnit.FEET)), DELTA);
    }

    @Test
    public void testDivision_NonCommutative() {
        Quantity<LengthUnit> a = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> b = new Quantity<>(5.0, LengthUnit.FEET);
        assertNotEquals(a.divide(b), b.divide(a));
    }

    @Test
    public void testDivision_ByZero() {
        assertThrows(ArithmeticException.class,
                () -> new Quantity<>(10.0, LengthUnit.FEET)
                        .divide(new Quantity<>(0.0, LengthUnit.FEET)));
    }

    @Test
    public void testDivision_WithLargeRatio() {
        assertEquals(1e6,
                new Quantity<>(1e6, WeightUnit.KILOGRAM)
                        .divide(new Quantity<>(1.0, WeightUnit.KILOGRAM)), DELTA);
    }

    @Test
    public void testDivision_WithSmallRatio() {
        assertEquals(1e-6,
                new Quantity<>(1.0, WeightUnit.KILOGRAM)
                        .divide(new Quantity<>(1e6, WeightUnit.KILOGRAM)), DELTA);
    }

    @Test
    public void testDivision_NullOperand() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(10.0, LengthUnit.FEET).divide(null));
    }

    @Test
    public void testDivision_CrossCategory() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity(10.0, LengthUnit.FEET)
                        .divide(new Quantity(5.0, WeightUnit.KILOGRAM)));
    }

    @Test
    public void testDivision_AllMeasurementCategories() {
        assertEquals(2.0,
                new Quantity<>(2000.0, WeightUnit.GRAM)
                        .divide(new Quantity<>(1.0, WeightUnit.KILOGRAM)), DELTA);
    }

    @Test
    public void testDivision_Associativity() {
        Quantity<LengthUnit> A = new Quantity<>(100.0, LengthUnit.FEET);
        Quantity<LengthUnit> B = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> C = new Quantity<>(2.0, LengthUnit.FEET);
        double left = A.divide(B) / C.getValue();
        double right = A.divide(
                new Quantity<>(B.getValue() / C.getValue(), LengthUnit.FEET)
        );
        assertNotEquals(left, right);
    }

    @Test
    public void testSubtractionAndDivision_Integration() {
        double result =
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(5.0, LengthUnit.FEET))
                        .divide(new Quantity<>(5.0, LengthUnit.FEET));
        assertEquals(1.0, result, DELTA);
    }

    @Test
    public void testSubtractionAddition_Inverse() {
        Quantity<LengthUnit> original =
                new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> result =
                original.add(new Quantity<>(5.0, LengthUnit.FEET))
                        .subtract(new Quantity<>(5.0, LengthUnit.FEET));
        assertEquals(original, result);
    }

    @Test
    public void testSubtraction_Immutability() {
        Quantity<LengthUnit> original =
                new Quantity<>(10.0, LengthUnit.FEET);
        original.subtract(new Quantity<>(5.0, LengthUnit.FEET));
        assertEquals(new Quantity<>(10.0, LengthUnit.FEET), original);
    }

    @Test
    public void testDivision_Immutability() {
        Quantity<LengthUnit> original =
                new Quantity<>(10.0, LengthUnit.FEET);
        original.divide(new Quantity<>(2.0, LengthUnit.FEET));
        assertEquals(new Quantity<>(10.0, LengthUnit.FEET), original);
    }

    @Test
    public void testSubtraction_PrecisionAndRounding() {
        Quantity<LengthUnit> result =
                new Quantity<>(1.005, LengthUnit.FEET)
                        .subtract(new Quantity<>(0.002, LengthUnit.FEET));
        assertEquals(1.00, result.getValue(), DELTA);
    }

    @Test
    public void testDivision_PrecisionHandling() {
        double result =
                new Quantity<>(1.0, LengthUnit.FEET)
                        .divide(new Quantity<>(3.0, LengthUnit.FEET));
        assertEquals(0.33, result, 0.001);

    }
}
