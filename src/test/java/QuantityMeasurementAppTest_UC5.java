
import bridgelabz_wipro_UC5.Length;
import bridgelabz_wipro_UC5.Quantity_Measurement_App;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuantityMeasurementAppTest_UC5 {

    @Test
    public void testFeetEquality(){
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);

        assertEquals(feet1, feet2);
    }

    @Test
    public void testInchesEquality(){
        Length inches1 = new Length(12.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(12.0, Length.LengthUnit.INCHES);

        assertEquals(inches1, inches2);
    }

    @Test
    public void testFeetInchesComparison(){
        Length inches = new Length(1.0, Length.LengthUnit.FEET);
        Length feet = new Length(12.0, Length.LengthUnit.INCHES);

        assertEquals(inches, feet);
    }

    @Test
    public void testFeetInequality(){
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(2.0, Length.LengthUnit.FEET);

        assertNotEquals(feet1,feet2);
    }

    @Test
    public void testInchesInequality(){
        Length inches1 = new Length(12.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(24.0, Length.LengthUnit.INCHES);

        assertNotEquals(inches1, inches2);
    }

    @Test
    public void testCrossUnitInequality(){
        Length feet = new Length(2.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);

        assertNotEquals(feet, inches);
    }

    @Test
    public void testCrossUnitInEquality(){
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(2.0, Length.LengthUnit.INCHES);

        assertNotEquals(feet,inches);
    }

    @Test
    public void testMultipleFeetComparison(){
        Length feet1 = new Length(2.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(3.0, Length.LengthUnit.FEET);

        assertNotEquals(feet1,feet2);
    }

    @Test
    public void yardEquals36Inches(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);

        assertEquals(yard, inches);
    }

    @Test
    public void centimeterEquals39Points3701Inches(){
        Length cm = new Length(100.0, Length.LengthUnit.CENTIMETERS);
        Length inches = new Length(39.3701, Length.LengthUnit.INCHES);

        assertEquals(cm, inches);
    }

    @Test
    public void threeFeetEqualsOneYard(){
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);

        assertEquals(feet, yard);
    }

    @Test
    public void thirtyPoint48CmEqualsOneFoot(){
        Length cm = new Length(30.48, Length.LengthUnit.CENTIMETERS);
        Length feet = new Length(1.0, Length.LengthUnit.FEET);

        assertEquals(cm, feet);
    }

    @Test
    public void yardNotEqualToInches(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);

        assertNotEquals(yard, inches);
    }

    public void referenceEqualitySameObject(){
        Length length = new Length(5.0, Length.LengthUnit.FEET);

        assertEquals(length, length);
    }

    public void equalsReturnFalseforNull(){
        Length length = new Length(5.0, Length.LengthUnit.FEET);

        assertEquals(length, length);
    }

    @Test
    public void reflexiveSymmetricAndTransitiveProperty(){
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        Length yard = new Length(0.333, Length.LengthUnit.YARDS);

        assertEquals(feet, inches);
        assertEquals(inches, yard);
        assertEquals(yard, feet);
    }

    @Test
    public void differentValueSameUnitNotEqual(){
        Length l1 = new Length(1.0, Length.LengthUnit.FEET);
        Length l2 = new Length(2.0, Length.LengthUnit.FEET);

        assertNotEquals(l1, l2);
    }

    @Test
    public void crossUnitEqualityDemonstrateMethod(){
        Length lengthInFeet = new Length(1.0, Length.LengthUnit.FEET);
        Length lengthInInches = new Length(12.0, Length.LengthUnit.INCHES);

        boolean result = Quantity_Measurement_App.demonstrateLengthEquality(
                lengthInFeet,
                lengthInInches
        );
        assertTrue(result);
    }

    @Test
    public void testInchesFeetComparison(){
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        Length feet = new Length(1.0, Length.LengthUnit.FEET);

        assertEquals(inches, feet);
    }

    @Test
    public void testEquality_YardToInches_EquivalentValue(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);

        assertEquals(yard, inches);
    }

    @Test
    public void testEquality_InchesToYard_EquivalentValue(){
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);

        assertEquals(inches, yard);
    }

    @Test
    public void TestEquality_centimeterToInches_EquivalentValue(){
        Length centimeter = new Length(1.0, Length.LengthUnit.CENTIMETERS);
        Length inches = new Length(0.393701, Length.LengthUnit.INCHES);
        assertEquals(centimeter, inches);
    }

    @Test
    public void testEquality_FeetToYard_EquivalentValue(){
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);

        assertEquals(feet, yard);
    }

    @Test
    public void PrecisionTolerance(){
        Length cm = new Length(30.48, Length.LengthUnit.CENTIMETERS);
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        assertEquals(cm, feet);
    }

    @Test
    public void NaNOrInfinite_Throws(){
        assertThrows(IllegalArgumentException.class, ()->
                new Length(Double.NaN, Length.LengthUnit.FEET));

        assertThrows(IllegalArgumentException.class, ()->
                new Length(Double.POSITIVE_INFINITY,
                        Length.LengthUnit.FEET));
    }

}
