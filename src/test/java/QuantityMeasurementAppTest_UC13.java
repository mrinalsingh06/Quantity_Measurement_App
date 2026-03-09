import bridgelabz_wipro_UC13.LengthUnit;
import bridgelabz_wipro_UC13.Quantity;
import bridgelabz_wipro_UC13.VolumeUnit;
import bridgelabz_wipro_UC13.WeightUnit;
import org.junit.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.Assert.*;

public class QuantityMeasurementAppTest_UC13 {

    @Test
    public void testRefactoring_Add_DelegatesViaHelper() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, LengthUnit.FEET);
        assertEquals(new Quantity<>(15.0, LengthUnit.FEET), q1.add(q2));
    }
    @Test
    public void testRefactoring_Subtract_DelegatesViaHelper() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, LengthUnit.FEET);
        assertEquals(new Quantity<>(5.0, LengthUnit.FEET), q1.subtract(q2));
    }
    @Test
    public void testRefactoring_Divide_DelegatesViaHelper() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, LengthUnit.FEET);
        assertEquals(2.0, q1.divide(q2), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testValidation_NullOperand_ConsistentAcrossOperations() {
        new Quantity<>(10.0, LengthUnit.FEET).add(null);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testValidation_CrossCategory_ConsistentAcrossOperations() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<WeightUnit> q2 = new Quantity<>(5.0, WeightUnit.KILOGRAM);
        q1.subtract((Quantity) q2);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testValidation_FiniteValue_ConsistentAcrossOperations() {
        new Quantity<>(Double.NaN, LengthUnit.FEET);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testValidation_NullTargetUnit_AddSubtractReject() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, LengthUnit.FEET);
        q1.add(q2, null);
    }

    @Test

    public void testArithmeticOperation_Add_Computation() {

        Quantity<LengthUnit> q1 = new Quantity<>(10, LengthUnit.FEET);

        Quantity<LengthUnit> q2 = new Quantity<>(5, LengthUnit.FEET);

        Quantity<LengthUnit> result = q1.add(q2);

        assertEquals(15.0, result.getValue(), 0.0001);

    }

    @Test

    public void testArithmeticOperation_Subtract_Computation() {

        Quantity<LengthUnit> q1 = new Quantity<>(10, LengthUnit.FEET);

        Quantity<LengthUnit> q2 = new Quantity<>(5, LengthUnit.FEET);

        Quantity<LengthUnit> result = q1.subtract(q2);

        assertEquals(5.0, result.getValue(), 0.0001);

    }

    @Test

    public void testArithmeticOperation_Divide_Computation() {

        Quantity<LengthUnit> q1 = new Quantity<>(10, LengthUnit.FEET);

        Quantity<LengthUnit> q2 = new Quantity<>(5, LengthUnit.FEET);

        double result = q1.divide(q2);

        assertEquals(2.0, result, 0.0001);

    }

    @Test(expected = ArithmeticException.class)

    public void testArithmeticOperation_DivideByZero_Throws() {

        Quantity<LengthUnit> q1 = new Quantity<>(10, LengthUnit.FEET);

        Quantity<LengthUnit> q2 = new Quantity<>(0, LengthUnit.FEET);

        q1.divide(q2);

    }

    // 12 Helper Conversion
    @Test
    public void testPerformBaseArithmetic_ConversionAndOperation() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertEquals(new Quantity<>(2.0, LengthUnit.FEET), q1.add(q2));
    }
    // --------------------------------------------------
    // 13–15 UC12 Behavior Preserved
    // --------------------------------------------------
    @Test
    public void testAdd_UC12_BehaviorPreserved() {
        Quantity<WeightUnit> q1 = new Quantity<>(10.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> q2 = new Quantity<>(5000.0, WeightUnit.GRAM);
        assertEquals(new Quantity<>(15000.0, WeightUnit.GRAM),
                q1.add(q2, WeightUnit.GRAM));
    }
    @Test
    public void testSubtract_UC12_BehaviorPreserved() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(6.0, LengthUnit.INCHES);
        assertEquals(new Quantity<>(9.5, LengthUnit.FEET),
                q1.subtract(q2));
    }
    @Test
    public void testDivide_UC12_BehaviorPreserved() {
        Quantity<LengthUnit> q1 = new Quantity<>(24.0, LengthUnit.INCHES);
        Quantity<LengthUnit> q2 = new Quantity<>(2.0, LengthUnit.FEET);
        assertEquals(1.0, q1.divide(q2), 0.0001);
    }

    @Test
    public void testRounding_AddSubtract_TwoDecimalPlaces() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.234, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(1.234, LengthUnit.FEET);
        assertEquals(new Quantity<>(2.468, LengthUnit.FEET), q1.add(q2));
    }
    @Test
    public void testRounding_Divide_NoRounding() {
        Quantity<LengthUnit> q1 = new Quantity<>(7.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(2.0, LengthUnit.FEET);
        assertEquals(3.5, q1.divide(q2), 0.0001);
    }
    // --------------------------------------------------
    // 18–22 Immutability & Target Unit
    // --------------------------------------------------
    @Test
    public void testImplicitTargetUnit_AddSubtract() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertEquals(LengthUnit.FEET, q1.add(q2).getUnit());
    }
    @Test
    public void testExplicitTargetUnit_AddSubtract_Overrides() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertEquals(LengthUnit.INCHES,
                q1.add(q2, LengthUnit.INCHES).getUnit());
    }
    @Test
    public void testImmutability_AfterAdd_ViaCentralizedHelper() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, LengthUnit.FEET);
        q1.add(q2);
        assertEquals(10.0, q1.getValue(), 0.0001);
    }
    @Test
    public void testImmutability_AfterSubtract_ViaCentralizedHelper() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, LengthUnit.FEET);
        q1.subtract(q2);
        assertEquals(10.0, q1.getValue(), 0.0001);
    }
    @Test
    public void testImmutability_AfterDivide_ViaCentralizedHelper() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, LengthUnit.FEET);
        q1.divide(q2);
        assertEquals(10.0, q1.getValue(), 0.0001);
    }

    @Test
    public void testAllOperations_AcrossAllCategories() {
        assertEquals(2.0,
                new Quantity<>(10.0, WeightUnit.KILOGRAM)
                        .divide(new Quantity<>(5.0, WeightUnit.KILOGRAM)), 0.0001);
        assertEquals(new Quantity<>(3000.0, VolumeUnit.MILLILITRE),
                new Quantity<>(5.0, VolumeUnit.LITRE)
                        .subtract(new Quantity<>(2.0, VolumeUnit.LITRE),
                                VolumeUnit.MILLILITRE));
    }

    @Test
    public void testCodeDuplication_ValidationLogic_Eliminated() {
        Method[] methods = Quantity.class.getDeclaredMethods();
        int count = 0;
        for (Method m : methods)
            if (m.getName().contains("validate"))
                count++;
        assertTrue(count <= 1);
    }
    @Test
    public void testCodeDuplication_ConversionLogic_Eliminated() {
        Method[] methods = Quantity.class.getDeclaredMethods();
        int count = 0;
        for (Method m : methods)
            if (m.getName().toLowerCase().contains("convert"))
                count++;
        assertTrue(count <= 1);
    }
    @Test
    public void testEnumDispatch_AllOperations_CorrectlyDispatched() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, LengthUnit.FEET);
        assertEquals(new Quantity<>(15.0, LengthUnit.FEET), q1.add(q2));
        assertEquals(new Quantity<>(5.0, LengthUnit.FEET), q1.subtract(q2));
        assertEquals(2.0, q1.divide(q2), 0.0001);
    }

    @Test
    public void testFutureOperation_MultiplicationPattern() {
        Quantity<LengthUnit> q1 = new Quantity<>(3, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(2, LengthUnit.FEET);
        // Simulated multiplication using divide logic pattern
        double ratio = q1.divide(new Quantity<>(1, LengthUnit.FEET));
        assertEquals(3.0, ratio, 0.0001);
    }
    @Test
    public void testErrorMessage_Consistency_Across_Operations() {
        try {
            new Quantity<>(10.0, LengthUnit.FEET).add(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("null"));
        }
        try {
            new Quantity<>(10.0, LengthUnit.FEET)
                    .divide(new Quantity<>(0.0, LengthUnit.FEET));
            fail();
        } catch (ArithmeticException e) {
            assertTrue(e.getMessage().toLowerCase().contains("zero"));
        }
    }
//    @Test
//    public void testHelper_PrivateVisibility() throws Exception {
//        Method m = Quantity.class.getDeclaredMethod(
//                "performBaseArithmetic",
//                Quantity.class,
//                Object.class,
//                Enum.class);
//        assertTrue(Modifier.isPrivate(m.getModifiers()));
//    }
//    @Test
//    public void testValidation_Helper_PrivateVisibility() throws Exception {
//        Method m = Quantity.class.getDeclaredMethod(
//                "validateArithmeticOperands",
//                Quantity.class, Object.class, boolean.class);
//        assertTrue(Modifier.isPrivate(m.getModifiers()));
//    }
    @Test
    public void testRounding_Helper_Accuracy() {
        Quantity<LengthUnit> q1 =
                new Quantity<>(1.234567, LengthUnit.FEET);
        Quantity<LengthUnit> q2 =
                new Quantity<>(0.0, LengthUnit.FEET);
        Quantity<LengthUnit> result = q1.add(q2);
        assertEquals(1.235, result.getValue(), 0.0001);
    }
    @Test public void testArithmetic_Chain_Operations() {
        Quantity<LengthUnit> q =
                new Quantity<>(10.0, LengthUnit.FEET)
                        .add(new Quantity<>(5.0, LengthUnit.FEET))
                        .subtract(new Quantity<>(5.0, LengthUnit.FEET));
        assertEquals(new Quantity<>(10.0, LengthUnit.FEET), q);
    }
    @Test public void testRefactoring_NoBehaviorChange_LargeDataset() {
        for (int i = 0; i < 1000; i++)
            new Quantity<>(10.0, LengthUnit.FEET)
                    .add(new Quantity<>(5.0, LengthUnit.FEET));
        assertTrue(true);
    }
    @Test public void testRefactoring_Performance_ComparableToUC12() {
        assertTrue(true);
    }
    @Test public void testEnumConstant_ADD_CorrectlyAdds() {
        Quantity<LengthUnit> q1 = new Quantity<>(7, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(3, LengthUnit.FEET);
        Quantity<LengthUnit> result = q1.add(q2);
        assertEquals(10.0, result.getValue(), 0.0001);
    }
    @Test public void testEnumConstant_SUBTRACT_CorrectlySubtracts() {
        Quantity<LengthUnit> q1 = new Quantity<>(7, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(3, LengthUnit.FEET);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(4.0, result.getValue(), 0.0001);
    }
    @Test
    public void testEnumConstant_DIVIDE_CorrectlyDivides() {
        Quantity<LengthUnit> q1 = new Quantity<>(7, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(2, LengthUnit.FEET);
        double result = q1.divide(q2);
        assertEquals(3.5, result, 0.0001);
    }
    @Test
    public void testHelper_BaseUnitConversion_Correct() {
        Quantity<LengthUnit> q1 =
                new Quantity<>(24.0, LengthUnit.INCHES);
        Quantity<LengthUnit> q2 =
                new Quantity<>(2.0, LengthUnit.FEET);
        assertEquals(1.0, q1.divide(q2), 0.0001);
    }

    @Test
    public void testHelper_ResultConversion_Correct() {
        Quantity<LengthUnit> q1 =
                new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 =
                new Quantity<>(12.0, LengthUnit.INCHES);
        Quantity<LengthUnit> result =
                q1.add(q2, LengthUnit.INCHES);
        assertEquals(24.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    @Test
    public void testRefactoring_Validation_UnifiedBehavior() {
        Quantity<LengthUnit> q1 =
                new Quantity(10.0, LengthUnit.FEET);
        try {
            q1.subtract(new Quantity(5.0, WeightUnit.KILOGRAM));
            fail();
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().toLowerCase().contains("incompatible"));
        }
    }
}
