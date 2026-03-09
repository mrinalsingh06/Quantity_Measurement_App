
import bridgelabz_wipro_UC4.Length;
import org.junit.Test;

import static org.junit.Assert.*;
public class Quantity_Measurement_AppTestUC4 {

    //1
    @Test
    public void testEquality_YardToYard_SameValue(){
        Length l1 = new Length(1.0, Length.LengthUnit.YARDS);
        Length l2 = new Length(1.0, Length.LengthUnit.YARDS);

        assertEquals(l1, l2);
    }

    // 2
    @Test
    public void testEquality_YardtoYard_DifferentValue(){
        Length l1 = new Length(1.0, Length.LengthUnit.YARDS);
        Length l2 = new Length(2.0, Length.LengthUnit.YARDS);

        assertNotEquals(l1, l2);
    }

    // 3
    @Test
    public void testEquality_YardToFeet_EquivalentValue(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length feet = new Length(3.0, Length.LengthUnit.FEET);

        assertEquals(yard, feet);
    }

    // 4
    @Test
    public void testEquality_FeetToYard_EquivalentValue(){
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);

        assertEquals(feet, yard);
    }

    // 5
    @Test
    public void testEquality_YardToInches_EquivalentValue(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);

        assertEquals(yard, inches);
    }

    // 6
    @Test
    public void testEquality_InchesToYard_EquivalentValue(){
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);

        assertEquals(inches, yard);
    }

    // 7
    @Test
    public void testEquality_YardToFeet_NonEquivalentValue(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length feet = new Length(2.0, Length.LengthUnit.FEET);

        assertNotEquals(yard, feet);
    }

    // 8
    @Test
    public void TestEquality_centimeterToInches_EquivalentValue(){
        Length centimeter = new Length(1.0, Length.LengthUnit.CENTIMETERS);
        Length inches = new Length(0.393701, Length.LengthUnit.INCHES);
        assertEquals(centimeter, inches);
    }

    // 9
    @Test
    public void TestEquality_centimeterToFeet_NonEquivalentValue(){
        Length centimeter = new Length(1.0, Length.LengthUnit.CENTIMETERS);
        Length feet = new Length(1.0, Length.LengthUnit.FEET);

        assertNotEquals(centimeter, feet);
    }

    // 10
    @Test
    public void testEquality_MultiUnit_TransitiveProperty(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);

        assertEquals(yard, feet);
        assertEquals(feet, inches);
        assertEquals(yard, inches);
    }

    // 11
    @Test
    public void testEquality_YardWithNull(){
        Length length = new Length(1.0, Length.LengthUnit.YARDS);

        assertNotEquals(length, null);
    }

    // 12
    @Test
    public void testEquality_YardSameReference(){
        Length length = new Length(1.0, Length.LengthUnit.YARDS);
        assertEquals(length, length);
    }

    // 13
    @Test
    public void testEquality_YardNullComparison(){
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        assertFalse(yard.equals(null));
    }

    // 14
    @Test
    public void testEquality_centimetersWithNullUnit(){
        Exception exception = assertThrows(
                IllegalArgumentException.class,()->new Length(10.0, null)
        );
        assertEquals("Unit cannot be null", exception.getMessage());
    }

    // 15
    @Test
    public void testEquality_CentimetersWithSameReference(){
        Length centimeters = new Length(100.0, Length.LengthUnit.CENTIMETERS);

        assertTrue(centimeters.equals(centimeters));
    }

    // 16
    @Test
    public void testEquality_CentimetersNullComparision(){
        Length centimeters = new Length(100.0, Length.LengthUnit.CENTIMETERS);

        assertFalse(centimeters.equals(null));
    }

    // 17
    @Test
    public void testEquality_AllUnit_ComplexScenario(){
        Length yards = new Length(2.0, Length.LengthUnit.YARDS);
        Length feet = new Length(6.0, Length.LengthUnit.FEET);
        Length inches = new Length(72.0, Length.LengthUnit.INCHES);

        assertTrue(yards.equals(feet));
        assertTrue(feet.equals(inches));
        assertTrue(yards.equals(inches));
    }
}
