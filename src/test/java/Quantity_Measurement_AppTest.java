import org.example.Length;
import org.example.LengthUnit;
import org.example.Quantity_Measurement_App;
import org.junit.Test;

import static org.junit.Assert.*;


public class Quantity_Measurement_AppTest {

      private static final double EPSILON = 0.001;

      @Test
    public void testLengthUnitEnum_FeetConstant(){
          assertEquals(12.0,
                  LengthUnit.FEET.convertToBaseUnit(1.0), EPSILON);
      }

      // 2

    @Test
    public void testLengthUnitEnum_InchesConstant(){
          assertEquals(12.0,
                  LengthUnit.INCHES.convertToBaseUnit(12.0), EPSILON);
    }

    //3
    @Test
    public void testLengthUnitEnum_YardsConstant(){
          assertEquals(36.0,
                  LengthUnit.YARDS.convertToBaseUnit(1.0), EPSILON);
    }

    // 4
    @Test
    public void testLengthUnitEnum_CentimetersConstant(){
          assertEquals(12.0,
                  LengthUnit.CENTIMETERS.convertToBaseUnit(30.48), EPSILON);
    }

    // 5
    @Test
    public void testConvertToBaseUnit_FeetToFeet(){
          assertEquals(60.0,
                  LengthUnit.FEET.convertToBaseUnit(5.0), EPSILON);
    }

    // 6
    @Test
    public void testConvertToBaseUnit_InchesToFeet(){
          assertEquals(12.0,
                  LengthUnit.INCHES.convertToBaseUnit(12.0), EPSILON);
    }

    // 7
    @Test
    public void testConvertToBaseUnit_YardsToFeet(){
          assertEquals(36.0,
                  LengthUnit.YARDS.convertToBaseUnit(1.0), EPSILON);
    }

    // 8
    @Test
    public void testConvertToBaseUnit_CentimetersToFeet(){
          assertEquals(12.0,
                  LengthUnit.CENTIMETERS.convertToBaseUnit(30.48), EPSILON);
    }

    // 9
    @Test
    public void testConvertFromBaseUnit_FeetToFeet(){
          assertEquals(0.014,
                  LengthUnit.FEET.convertFromBaseUnit(0.167), EPSILON);
    }

    // 10
    @Test
    public void testConvertFromBaseUnit_FeetToInches(){
          assertEquals(1.0,
                  LengthUnit.INCHES.convertFromBaseUnit(1.0), EPSILON);
    }

    // 11
    @Test
    public void testConvertFromBaseUnit_FeetToYards(){
          assertEquals(0.083,
                  LengthUnit.YARDS.convertFromBaseUnit(3.0), EPSILON);
    }

    // 12
    @Test
    public void testConvertFromBaseUnit_FeetToCentiMeters(){
          assertEquals(2.54,
                  LengthUnit.CENTIMETERS.convertFromBaseUnit(1.0), EPSILON);
    }

    // 13
    @Test
    public void testQuantityLengthRefactored_Equality(){
          Length l1 = new Length(1.0, LengthUnit.FEET);
          Length l2 = new Length(12.0, LengthUnit.INCHES);
          assertTrue(l1.equals(l2));
    }

    // 14
    @Test
    public void testQuantityLengthRefactored_convertTo(){
          Length result = new Length(1.0, LengthUnit.FEET)
                  .convertTo(LengthUnit.INCHES);
          assertEquals(new Length(12.0, LengthUnit.INCHES), result);
    }

    // 15
    @Test
    public void testQuantityLengthRefactored_Add(){
        Length result = new Length(1.0, LengthUnit.FEET)
                .add(new Length(12.0, LengthUnit.INCHES));
        assertEquals(new Length(2.0, LengthUnit.FEET), result);
    }

    // 16
    @Test
    public void testQuantityLengthRefactored_AddWithTargetUnit(){
        Length result = new Length(1.0, LengthUnit.FEET)
                .add(new Length(12.0, LengthUnit.INCHES),
                        LengthUnit.YARDS);
        assertEquals(new Length(0.667, LengthUnit.YARDS), result);
    }

    // 17
    @Test
    public void testQuantityLengthRefactored_NullUnit(){
          assertThrows(IllegalArgumentException.class,
                  ()->new Length(1.0, null));
    }

    // 18
    @Test
    public void testQuantityLengthRefactored_InvalidValue(){
        assertThrows(IllegalArgumentException.class,
                ()->new Length(Double.NaN, LengthUnit.FEET));
    }

    // 19
    @Test
    public void testBackwardCompatibility_UC1EqualityTests(){
          assertTrue(new Length(36.0, LengthUnit.INCHES)
                  .equals(new Length(1.0, LengthUnit.YARDS)));
    }

    // 20
    @Test
    public void testBackwardCompatibility_UC5ConversionTest(){
          Length result = new Length(1.0,
                  LengthUnit.FEET).convertTo(
                          LengthUnit.YARDS);
          assertEquals(new Length(0.333, LengthUnit.YARDS), result);
    }

    // 21
    @Test
    public void testBackwardCompatibility_UC6AdditionTest(){
        Length result = new Length(1.0,
                LengthUnit.YARDS).add( new Length(3.0,
                        LengthUnit.FEET), LengthUnit.YARDS);
        assertEquals(new Length(2.0, LengthUnit.YARDS), result);
    }

    // 22
    @Test
    public void testBackwardCompatibility_UC7AdditionWithTargetUnitTests(){
        Length result = new Length(1.0,
                LengthUnit.FEET).add( new Length(12.0,
                LengthUnit.INCHES), LengthUnit.INCHES);
        assertEquals(new Length(24.0, LengthUnit.INCHES), result);
    }

    // 23
    @Test
    public void testArchitecturalScalability_MultipleCategories(){
          assertNotNull(LengthUnit.FEET);
    }

    // 24
    @Test
    public void testRoundTripConversion_RefactoredDesign(){
          Length original = new Length(5.0, LengthUnit.FEET);
          Length converted = original.convertTo(LengthUnit.INCHES)
                  .convertTo(LengthUnit.FEET);
          assertEquals(original, converted);
    }

    // 25
    @Test
    public void testUnitImmutability(){
          assertThrows(NoSuchFieldException.class,
                  ()-> LengthUnit.class.getDeclaredField("ConversionFactorToFeet"));
    }


    // UC7

//    @Test
//    public void testAddition_ExplicitTargetUnit_Feet(){
//        Length result = new Length(1.0, Length.LengthUnit.FEET).add(
//                new Length(12.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.FEET);
//        assertEquals(new Length(2.0, Length.LengthUnit.FEET), result);
//    }
//
//    @Test
//    public void testAddition_ExplicitTargetUnit_Inches(){
//        Length result = new Length(1.0, Length.LengthUnit.FEET).add(
//                new Length(12.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.INCHES);
//        assertEquals(new Length(24.0, Length.LengthUnit.INCHES), result);
//    }
//
//    @Test
//    public void testAddition_ExplicitTargetUnit_Yards(){
//        Length result = new Length(1.0, Length.LengthUnit.FEET).add(
//                new Length(12.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.YARDS);
//
//        assertEquals(0.667, result.getValue(), EPSILON);
//    }
//
//    // 4
//    @Test
//    public void testAddition_ExplicitTargetUnit_Centimeters(){
//        Length result = new Length(1.0, Length.LengthUnit.INCHES).add(
//                new Length(1.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.CENTIMETERS);
//        assertEquals(new Length(5.08, Length.LengthUnit.CENTIMETERS), result);
//    }
//
//    // 5
//    @Test
//    public void testAddition_ExplicitTargetUnit_SameAsFirstOperand(){
//        Length result = new Length(2.0, Length.LengthUnit.YARDS).add(
//                new Length(3.0, Length.LengthUnit.FEET),
//                Length.LengthUnit.YARDS);
//        assertEquals(new Length(3.0, Length.LengthUnit.YARDS), result);
//    }
//
//    // 6
//    @Test
//    public void testAddition_ExplicitTargetUnit_SameAsSecondOperand(){
//        Length result = new Length(2.0, Length.LengthUnit.YARDS).add(
//                new Length(9.0, Length.LengthUnit.FEET),
//                Length.LengthUnit.FEET);
//        assertEquals(new Length(15.0, Length.LengthUnit.FEET), result);
//    }
//
//    // 7
//    @Test
//    public void testAddition_ExplicitTargetUnit_Commutativity(){
//        Length result1 = new Length(1.0, Length.LengthUnit.FEET).add(
//                new Length(12.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.YARDS);
//
//        Length result2 = new Length(12.0, Length.LengthUnit.INCHES).add(
//                new Length(1.0, Length.LengthUnit.FEET),
//                Length.LengthUnit.YARDS);
//        assertEquals(result1, result2);
//    }
//
//    // 8
//    @Test
//    public void testAddition_ExplicitTargetUnit_WithZero(){
//        Length result = new Length(5.0, Length.LengthUnit.FEET).add(
//                new Length(0.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.YARDS);
//        assertEquals(new Length(1.667, Length.LengthUnit.YARDS), result);
//    }
//
//    // 9
//    @Test
//    public void testAddition_ExplicitTargetUnit_NegativeValues(){
//        Length result = new Length(5.0, Length.LengthUnit.FEET).add(
//                new Length(-2.0, Length.LengthUnit.FEET),
//                Length.LengthUnit.INCHES);
//        assertEquals(new Length(36.0, Length.LengthUnit.INCHES), result);
//    }
//
//    // 10
//    @Test
//    public void testAddition_ExplicitTargetUnit_NullTargetUnit(){
//        assertThrows(NullPointerException.class,
//                ()-> new Length(1.0, Length.LengthUnit.FEET)
//                        .add(new Length
//                                (12.0, Length.LengthUnit.INCHES),
//                                null));
//
//    }
//
//    // 11
//    @Test
//    public void testAddition_ExplicitTargetUnit_LargeToSmallScale(){
//        Length result = new Length(1000.0, Length.LengthUnit.FEET).add(
//                new Length(500.0, Length.LengthUnit.FEET),
//                Length.LengthUnit.INCHES);
//        assertEquals(new Length(18000.0, Length.LengthUnit.INCHES), result);
//    }
//
//    // 12
//    @Test
//    public void testAddition_ExplicitTargetUnit_SmallToLargeScale(){
//        Length result = new Length(12.0, Length.LengthUnit.INCHES).add(
//                new Length(12.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.YARDS);
//        assertEquals(new Length(0.667, Length.LengthUnit.YARDS), result);
//    }
//
//    // 13
//    @Test
//    public void testAddition_ExplicitTargetUnit_AllUnitCombinations(){
//    }
//
//    // 14
//    @Test
//    public void testAddition_ExplicitTargetUnit_PrecisionTolerance(){
//        Length result = new Length(1.0, Length.LengthUnit.FEET).add(
//                new Length(1.0, Length.LengthUnit.INCHES),
//                Length.LengthUnit.YARDS);
//        assertEquals(new Length(0.361, Length.LengthUnit.YARDS), result);
//    }



//    @Test
//    public void testFeetEquality(){
//        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
//        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);
//
//        assertEquals(feet1, feet2);
//    }
//
//    @Test
//    public void testInchesEquality(){
//        Length inches1 = new Length(12.0, Length.LengthUnit.INCHES);
//        Length inches2 = new Length(12.0, Length.LengthUnit.INCHES);
//
//        assertEquals(inches1, inches2);
//    }
//
//    @Test
//    public void testFeetInchesComparison(){
//        Length inches = new Length(1.0, Length.LengthUnit.FEET);
//        Length feet = new Length(12.0, Length.LengthUnit.INCHES);
//
//        assertEquals(inches, feet);
//    }
//
//    @Test
//    public void testFeetInequality(){
//        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
//        Length feet2 = new Length(2.0, Length.LengthUnit.FEET);
//
//        assertNotEquals(feet1,feet2);
//    }
//
//    @Test
//    public void testInchesInequality(){
//        Length inches1 = new Length(12.0, Length.LengthUnit.INCHES);
//        Length inches2 = new Length(24.0, Length.LengthUnit.INCHES);
//
//        assertNotEquals(inches1, inches2);
//    }
//
//    @Test
//    public void testCrossUnitInequality(){
//        Length feet = new Length(2.0, Length.LengthUnit.FEET);
//        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
//
//        assertNotEquals(feet, inches);
//    }
//
//    @Test
//    public void testCrossUnitInEquality(){
//        Length feet = new Length(1.0, Length.LengthUnit.FEET);
//        Length inches = new Length(2.0, Length.LengthUnit.INCHES);
//
//        assertNotEquals(feet,inches);
//    }
//
//    @Test
//    public void testMultipleFeetComparison(){
//        Length feet1 = new Length(2.0, Length.LengthUnit.FEET);
//        Length feet2 = new Length(3.0, Length.LengthUnit.FEET);
//
//        assertNotEquals(feet1,feet2);
//    }
//
//    @Test
//    public void yardEquals36Inches(){
//        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
//        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
//
//        assertEquals(yard, inches);
//    }
//
//    @Test
//    public void centimeterEquals39Points3701Inches(){
//        Length cm = new Length(100.0, Length.LengthUnit.CENTIMETERS);
//        Length inches = new Length(39.3701, Length.LengthUnit.INCHES);
//
//        assertEquals(cm, inches);
//    }
//
//    @Test
//    public void threeFeetEqualsOneYard(){
//        Length feet = new Length(3.0, Length.LengthUnit.FEET);
//        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
//
//        assertEquals(feet, yard);
//    }
//
//    @Test
//    public void thirtyPoint48CmEqualsOneFoot(){
//        Length cm = new Length(30.48, Length.LengthUnit.CENTIMETERS);
//        Length feet = new Length(1.0, Length.LengthUnit.FEET);
//
//        assertEquals(cm, feet);
//    }
//
//    @Test
//    public void yardNotEqualToInches(){
//        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
//        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
//
//        assertNotEquals(yard, inches);
//    }
//
//    public void referenceEqualitySameObject(){
//        Length length = new Length(5.0, Length.LengthUnit.FEET);
//
//        assertEquals(length, length);
//    }
//
//    public void equalsReturnFalseforNull(){
//        Length length = new Length(5.0, Length.LengthUnit.FEET);
//
//        assertEquals(length, length);
//    }
//
//    @Test
//    public void reflexiveSymmetricAndTransitiveProperty(){
//        Length feet = new Length(1.0, Length.LengthUnit.FEET);
//        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
//        Length yard = new Length(0.333, Length.LengthUnit.YARDS);
//
//        assertEquals(feet, inches);
//        assertEquals(inches, yard);
//        assertEquals(yard, feet);
//    }
//
//    @Test
//    public void differentValueSameUnitNotEqual(){
//        Length l1 = new Length(1.0, Length.LengthUnit.FEET);
//        Length l2 = new Length(2.0, Length.LengthUnit.FEET);
//
//        assertNotEquals(l1, l2);
//    }
//
//    @Test
//    public void crossUnitEqualityDemonstrateMethod(){
//        Length lengthInFeet = new Length(1.0, Length.LengthUnit.FEET);
//        Length lengthInInches = new Length(12.0, Length.LengthUnit.INCHES);
//
//        boolean result = Quantity_Measurement_App.demonstrateLengthEquality(
//                lengthInFeet,
//                lengthInInches
//        );
//        assertTrue(result);
//    }
//
//    @Test
//    public void testInchesFeetComparison(){
//        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
//        Length feet = new Length(1.0, Length.LengthUnit.FEET);
//
//        assertEquals(inches, feet);
//    }
//
//    @Test
//    public void testEquality_YardToInches_EquivalentValue(){
//        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
//        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
//
//        assertEquals(yard, inches);
//    }
//
//    @Test
//    public void testEquality_InchesToYard_EquivalentValue(){
//        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
//        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
//
//        assertEquals(inches, yard);
//    }
//
//    @Test
//    public void TestEquality_centimeterToInches_EquivalentValue(){
//        Length centimeter = new Length(1.0, Length.LengthUnit.CENTIMETERS);
//        Length inches = new Length(0.393701, Length.LengthUnit.INCHES);
//        assertEquals(centimeter, inches);
//    }
//
//    @Test
//    public void testEquality_FeetToYard_EquivalentValue(){
//        Length feet = new Length(3.0, Length.LengthUnit.FEET);
//        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
//
//        assertEquals(feet, yard);
//    }
//
//    @Test
//    public void PrecisionTolerance(){
//        Length cm = new Length(30.48, Length.LengthUnit.CENTIMETERS);
//        Length feet = new Length(1.0, Length.LengthUnit.FEET);
//        assertEquals(cm, feet);
//    }
//
//    @Test
//    public void NaNOrInfinite_Throws(){
//        assertThrows(IllegalArgumentException.class, ()->
//                new Length(Double.NaN, Length.LengthUnit.FEET));
//
//        assertThrows(IllegalArgumentException.class, ()->
//                new Length(Double.POSITIVE_INFINITY,
//                        Length.LengthUnit.FEET));
//    }
//
//    // UC6
//
//    //1
//    @Test
//    public void testAddition_SameUnit_FeetPlusFeet(){
//        Length result = new Length(1.0,
//                Length.LengthUnit.FEET)
//                .add(new Length(2.0,
//                        Length.LengthUnit.FEET));
//        assertEquals(new Length(3.0,
//                Length.LengthUnit.FEET), result);
//    }
//
//    // 2
//    @Test
//    public void testAddition_SameUnit_InchPlusInch(){
//        Length result = new Length(6.0,
//                Length.LengthUnit.INCHES)
//                .add(new Length(6.0,
//                        Length.LengthUnit.INCHES));
//        assertEquals(new Length(12.0,
//                Length.LengthUnit.INCHES), result);
//    }
//
//    // 3
//    @Test
//    public void testAddition_CrossUnit_FeetPlusInches(){
//        Length result = new Length(1.0,
//                Length.LengthUnit.FEET)
//                .add(new Length(12.0,
//                        Length.LengthUnit.INCHES));
//        assertEquals(new Length(2.0,
//                Length.LengthUnit.FEET), result);
//    }
//
//    // 4
//    @Test
//    public void testAddition_CrossUnit_InchPlusFeet(){
//        Length result = new Length(12.0,
//                Length.LengthUnit.INCHES)
//                .add(new Length(1.0,
//                        Length.LengthUnit.FEET));
//        assertEquals(new Length(24.0,
//                Length.LengthUnit.INCHES), result);
//    }
//
//    // 5
//    @Test
//    public void testAddition_CrossUnit_YardPlusFeet(){
//        Length result = new Length(1.0,
//                Length.LengthUnit.YARDS)
//                .add(new Length(3.0,
//                        Length.LengthUnit.FEET));
//        assertEquals(new Length(2.0,
//                Length.LengthUnit.YARDS), result);
//    }
//
//    // 6
//    @Test
//    public void testAddition_CrossUnit_CentimeterPlusInch(){
//        Length result = new Length(2.54,
//                Length.LengthUnit.CENTIMETERS)
//                .add(new Length(1.0,
//                        Length.LengthUnit.INCHES));
//        assertEquals(new Length(5.08,
//                Length.LengthUnit.CENTIMETERS), result);
//    }
//
//    // 7
//    @Test
//    public void testAddition_Commutativity(){
//        Length result1 = new Length(1.0,
//                Length.LengthUnit.FEET)
//                .add(new Length(12.0,
//                        Length.LengthUnit.INCHES));
//
//        Length result2 = new Length(12.0,
//                Length.LengthUnit.INCHES)
//                .add(new Length(1.0,
//                        Length.LengthUnit.FEET));
//
//        assertEquals(result1, result2);
//    }
//
//    // 8
//    @Test
//    public void testAddition_WithZero(){
//        Length result = new Length(5.0,
//                Length.LengthUnit.FEET)
//                .add(new Length(0.0,
//                        Length.LengthUnit.INCHES));
//
//        assertEquals(new Length(5.0,
//                Length.LengthUnit.FEET), result);
//    }
//
//    // 9
//    @Test
//    public void testAddition_NegativeValues(){
//        Length result = new Length(5.0,
//                Length.LengthUnit.FEET)
//                .add(new Length(-2.0,
//                        Length.LengthUnit.FEET));
//
//        assertEquals(new Length(3.0,
//                Length.LengthUnit.FEET), result);
//    }
//
//    // 10
//    @Test
//    public void testAddition_NullSecondOperand(){
//        Length length = new Length(1.0,
//                Length.LengthUnit.FEET);
//
//        assertThrows(IllegalArgumentException.class,
//                ()-> length.add(null));
//    }
//
//    // 11
//    @Test
//    public void testAddition_LargeValues(){
//        Length result = new Length(1000000.0,
//                Length.LengthUnit.FEET)
//                .add(new Length(1000000.0,
//                        Length.LengthUnit.FEET));
//
//        assertEquals(new Length(2000000.0,
//                Length.LengthUnit.FEET), result);
//    }
//
//    // 12
//    @Test
//    public void testAddition_SmallValues(){
//        Length result = new Length(0.001,
//                Length.LengthUnit.FEET)
//                .add(new Length(0.002,
//                        Length.LengthUnit.FEET));
//
//        assertEquals(new Length(0.003,
//                Length.LengthUnit.FEET), result);
//    }

}