package bridgelabz_wipro_UC2;

// uc-1
public class Quantity_Measurement_App {

    // inner class represent feet measurement
    // static is used so we can create Feet objects without creating an outer class object
    // this class follows encapsulation and immutability
    public static class Feet{

        // Encapsulated immutable value
        // private so cannot be accessed directly outside the class/encapsulation
        // final to achive immutability as it cannot be changed
        // double to support decimal values
        private final double value;

        // Constructor with validation
        // this initilize the value variable
        // validation, if user pass negative value program throws exception
        // Ensure objects always contains vaild data
        public Feet(double value){
            if (value < 0) {
                throw new IllegalArgumentException("Feet value cannot be negative");
            }
            // assigns constructor input to instance variable
            this.value = value;
        }

        // Getter may need in future
        // provides controlled access to private variables
        // used in main method to print values
        public double getValue(){
            return value;
        }

        // Override equals method
        // used to compare two feet objects logically not by memory reference
        @Override
        public boolean equals(Object obj){

            // same reference check
            // if both reference point to the same object then equal
            if (this == obj){
                return true;
            }

            // Null or different class check
            // if obj is null then not equal
            // if obj is not of type Feet then not equal
            // and helps with ClassCastException
            if (obj == null || this.getClass() != obj.getClass()){
                return false;
            }

            // Type casting
            // Converts object into feet type after type check
            Feet other = (Feet) obj;

            // Comparing double values
            // returns ture if both values are equal
            return
                    Double.compare(this.value, other.value) == 0;
        }
    }

    // For Inch
    public static class Inches{

        private final double value;

        public Inches(double value){
            if (value < 0) {
                throw new IllegalArgumentException("Inches cannot be in negative");
            }
            this.value = value;
        }

        public double getValue(){
            return value;
        }

        @Override
        public boolean equals(Object obj){

            if (this == obj){
                return true;
            }

            if (obj == null || this.getClass() != obj.getClass()){
                return false;
            }

            Inches other = (Inches) obj;

            return
                    Double.compare(this.value, other.value) == 0;
        }
    }


    public static void demonstrateFeetEquality() {

        // object created and hardcoded user input
        // constructor stores value inside value variable
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        // compare using equals method, call overriden equals method and compare internal values

        boolean resultFeet = feet1.equals(feet2);

        System.out.println("1st value: " + feet1.getValue() + " ft and 2nd Value: " +
                feet2.getValue() + " ft ");
        System.out.println("Result for feet are ( " + resultFeet + ")");
    }

    public static void demonstrateInchesEquality() {

        Inches inch1 = new Inches(1.0);
        Inches inch2 = new Inches(1.0);

        boolean resultInches = inch1.equals(inch2);

        System.out.println("1st value: " + inch1.getValue() + " inch and 2nd Value: " +
                inch2.getValue() + " inch ");
        System.out.println("Result for Inch are ( " + resultInches + ")");
    }

    public static void main(String[] args) {
        demonstrateFeetEquality();
        demonstrateInchesEquality();
    }
}

// user gives input
// Feet objects created
// validation
// equals() compares values