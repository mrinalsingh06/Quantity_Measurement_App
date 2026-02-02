import org.example.Length;
import org.example.Quantity_Measurement_App;
import org.junit.Test;

import static org.junit.Assert.*;


public class Quantity_Measurement_AppTest {

    // feet to feet same value
    @Test
    public void testFeetEquality(){
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);

        assertEquals(feet1, feet2);
    }

    // inch to inch same value
    @Test
    public void testInchesEquality(){
        Length inches1 = new Length(12.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(12.0, Length.LengthUnit.INCHES);

        assertEquals(inches1, inches2);
    }

    // feet to inch equal value
    @Test
    public void testFeetInchesComparison(){
        Length inches = new Length(1.0, Length.LengthUnit.FEET);
        Length feet = new Length(12.0, Length.LengthUnit.INCHES);

        assertEquals(inches, feet);
    }

    // inch to feet equal value
    @Test
    public void testInchesFeetComparison(){
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        Length feet = new Length(1.0, Length.LengthUnit.FEET);

        assertEquals(inches, feet);
    }

    // feet to feet different value
    @Test
    public void testFeetInequality(){
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(2.0, Length.LengthUnit.FEET);

        assertNotEquals(feet1,feet2);
    }

    // inch to inch different value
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

    // null unit
    // java not allows invalid enum values, testing constructor rejects null unit
    @Test
    public void testEquality_NullUnit(){
        assertThrows(IllegalArgumentException.class,
                ()-> new Length(0.0, null));
    }

    // Invalid unit
    @Test
    public void testEquality_InvalidUnit(){
        Exception exception = assertThrows(IllegalArgumentException.class,
                ()->new Length(1.0, null));
    }

    // same reference
    public void testSameReference(){
        Length length = new Length(1.0, Length.LengthUnit.FEET);

        assertEquals(length, length);
    }

    @Test
    public void testNullComparison(){
        Length length = new Length(1.0, Length.LengthUnit.FEET);

        assertNotEquals(length, null);
    }


}


