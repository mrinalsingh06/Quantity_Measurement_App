package bridgelabz_wipro_UC3;

// uc-1
public class Quantity_Measurement_App {

    // Accepts two length objects using length.equal() and return true and false
    // centralize equality checking, also make code reuseable, also follow encapsulation
    // keeps comparison logic inside length
    public static boolean demonstrateLengthEquality(Length length1, Length length2){
        return length1.equals(length2);
    }

    // test equality when both units and values are same
    // this verifies value based equality, not reference equality
    public static void demonstrateFeetEquality(){
        Length l1 = new Length(1.0, Length.LengthUnit.FEET);
        Length l2 = new Length(1.0, Length.LengthUnit.FEET);
        System.out.println("Feet Equality: " + l1.equals(l2));
    }

    public static void demonstrateInchesEquality(){
        Length l1 = new Length(12.0, Length.LengthUnit.INCHES);
        Length l2 = new Length(12.0, Length.LengthUnit.INCHES);
        System.out.println("Inches Equality: " + l1.equals(l2));
    }

    // Cross unit comparison, shows unit independent equality
    // different units are compared by converting both values into a common base unit
    public static void demonstrateFeetInchesComparison(){
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        System.out.println("Feet & Inches comparison: " + feet.equals(inches));
    }

    public static void main(String[] args) {
        demonstrateFeetEquality();
        demonstrateInchesEquality();
        demonstrateFeetInchesComparison();
    }
}
