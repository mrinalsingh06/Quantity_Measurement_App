import org.example.Quantity_Measurement_App;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;


public class Quantity_Measurement_AppTest {

    // for feet
    @Test
    public void TestFeetEquality_sameValue(){
        Quantity_Measurement_App.Feet f1 = new Quantity_Measurement_App.Feet(1.0);
        Quantity_Measurement_App.Feet f2 = new Quantity_Measurement_App.Feet(1.0);

        assertEquals(f1, f2);
    }

    @Test
    public void TestFeetEquality_differentValue(){
        Quantity_Measurement_App.Feet f1 = new Quantity_Measurement_App.Feet(1.0);
        Quantity_Measurement_App.Feet f2 = new Quantity_Measurement_App.Feet(2.0);

        assertNotEquals(f1, f2);
    }

    @Test
    public void TestFeetEquality_nullComparision(){
        Quantity_Measurement_App.Feet f1 = new Quantity_Measurement_App.Feet(1.0);

        assertNotEquals(f1, null);
    }

    @Test
    public void TestFeetEquality_differentClass(){
        Quantity_Measurement_App.Feet f1 = new Quantity_Measurement_App.Feet(1.0);

        String otherObject = "Its different class";
        assertNotEquals(f1, otherObject);
    }

    @Test
    public void TestFeetEquality_sameReference(){
        Quantity_Measurement_App.Feet f1 = new Quantity_Measurement_App.Feet(3.0);

        assertEquals(f1, f1);
    }

    @Test
    public void TestMainMethodExecution(){
        Quantity_Measurement_App.main(new String[]{});
    }

    // for inch

    @Test
    public void TestInchesEquality_sameValue(){
        Quantity_Measurement_App.Inches i1 = new Quantity_Measurement_App.Inches(1.0);
        Quantity_Measurement_App.Inches i2 = new Quantity_Measurement_App.Inches(1.0);

        assertEquals(i1, i2);
    }

    @Test
    public void TestInchesEquality_differentValue(){
        Quantity_Measurement_App.Inches i1 = new Quantity_Measurement_App.Inches(1.0);
        Quantity_Measurement_App.Inches i2 = new Quantity_Measurement_App.Inches(2.0);

        assertNotEquals(i1, i2);
    }

    @Test
    public void TestInchesEquality_nullComparision(){
        Quantity_Measurement_App.Inches i1 = new Quantity_Measurement_App.Inches(1.0);

        assertNotEquals(i1, null);
    }

    @Test
    public void TestInchesEquality_differentClass(){
        Quantity_Measurement_App.Inches i1 = new Quantity_Measurement_App.Inches(1.0);

        String otherObject = "Its different class";
        assertNotEquals(i1, otherObject);
    }

    @Test
    public void TestInchesEquality_sameReference(){
        Quantity_Measurement_App.Inches i1 = new Quantity_Measurement_App.Inches(3.0);

        assertEquals(i1, i1);
    }

}


