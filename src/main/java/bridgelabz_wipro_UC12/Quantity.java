package bridgelabz_wipro_UC12;

public class Quantity <U extends IMeasurable>{

    private final double value;
    private final U unit;

    public Quantity(double value, U unit){
        if (unit == null)
            throw new IllegalArgumentException("Unit cannot be null");

        if (Double .isNaN(value) || Double.isInfinite(value))
            throw new IllegalArgumentException("Invalid value");

        this.value = (value);
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public U getUnit() {
        return unit;
    }

    public Quantity<U> convertTo(U targetUnit){
        if (!
                unit.getClass().equals(targetUnit.getClass()))
            throw new
                    IllegalArgumentException("Incompatible unit types");

        double baseValue = unit.convertToBaseUnit(value);
        double converted = targetUnit.convertFromBaseUnit(baseValue);

        return new Quantity<>(converted, targetUnit);
    }

    public Quantity<U> add(Quantity<U> other){
        if (!
                unit.getClass().equals(other.unit.getClass()))
            throw new
                    IllegalArgumentException("Incompatible unit types");

        double base1 = unit.convertToBaseUnit(value);
        double base2 = other.unit.convertToBaseUnit(other.value);
        double sumBase = base1+base2;
        double result = unit.convertFromBaseUnit(sumBase);

        return new Quantity<>(result, unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit){
        if (!
                unit.getClass().equals(other.unit.getClass()))
            throw new
                    IllegalArgumentException("Incompatible unit types");

        double base1 = unit.convertToBaseUnit(value);
        double base2 = other.unit.convertToBaseUnit(other.value);
        double sumBase = base1+base2;
        double result = unit.convertFromBaseUnit(sumBase);

        return new Quantity<>(result, targetUnit);
    }

    // ================================
    // UC12 - SUBTRACTION (Implicit)
    // ================================
    public Quantity<U> subtract(Quantity<U> other) {
        if (other == null)
            throw new IllegalArgumentException("Other quantity cannot be null");

        if (!this.unit.getClass().equals(other.unit.getClass()))
            throw new IllegalArgumentException("Cross-category subtraction not allowed");

        double base1 = unit.convertToBaseUnit(this.value);
        double base2 = other.unit.convertToBaseUnit(other.value);
        double baseResult = base1 - base2;
        double result = unit.convertFromBaseUnit(baseResult);
        result = Math.round(result * 100.0) / 100.0;

        return new Quantity<>(result, this.unit);
    }

    // =====================================
    // UC12 - SUBTRACTION (Explicit Target)
    // =====================================
    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        if (other == null || targetUnit == null)
            throw new IllegalArgumentException("Arguments cannot be null");

        if (!this.unit.getClass().equals(other.unit.getClass()))
            throw new IllegalArgumentException("Cross-category subtraction not allowed");

        double base1 = unit.convertToBaseUnit(this.value);
        double base2 = other.unit.convertToBaseUnit(other.value);
        double baseResult = base1 - base2;
        double result = targetUnit.convertFromBaseUnit(baseResult);
        result = Math.round(result * 100.0) / 100.0;

        return new Quantity<>(result, targetUnit);
    }

    // ==========================
    // UC12 - DIVISION
    // ==========================
    public double divide(Quantity<U> other) {
        if (other == null)
            throw new IllegalArgumentException("Other quantity cannot be null");

        if (!this.unit.getClass().equals(other.unit.getClass()))
            throw new IllegalArgumentException("Cross-category division not allowed");

        double base1 = unit.convertToBaseUnit(this.value);
        double base2 = other.unit.convertToBaseUnit(other.value);
        if (base2 == 0)
            throw new ArithmeticException("Division by zero");
        double result = base1 / base2;
        return Math.round(result * 100.0) / 100.0;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj)
            return true;
        if (!(obj instanceof Quantity<?> other))
            return false;
        if (!unit.getClass().equals(other.unit.getClass()))
            return false;

        double base1 = unit.convertToBaseUnit(value);
        double base2 = other.unit.convertToBaseUnit(other.value);

        return Double.compare(base1, base2) == 0;
    }

    @Override
    public int hashCode(){
        return
                Double.hashCode(unit.convertToBaseUnit(value));
    }

    @Override
    public String toString(){
        return value + " " + unit.getUnitName();
    }

//    private double round(double value){
//        return Math.round(value*100.0)/100.0;
//    }

    public static void main(String[] args) {

        Quantity<LengthUnit> lengthInFeet =
                new Quantity<>(10.0, LengthUnit.FEET);

        Quantity<LengthUnit> lengthInInches =
                new Quantity<>(120.0, LengthUnit.INCHES);

        System.out.println("Are lengths equal? " +
                lengthInFeet.equals(lengthInInches));

        Quantity<WeightUnit> weightInKg =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> weightInGram =
                new Quantity<>(1000.0, WeightUnit.GRAM);

        System.out.println("Are weights equal? " +
                weightInKg.equals(weightInGram));

        System.out.println("10 feet in inches: " +
                lengthInFeet.convertTo(LengthUnit.INCHES));

        Quantity<LengthUnit> totalLength =
                lengthInFeet.add(lengthInInches, LengthUnit.FEET);

        System.out.println("Total length in feet: " + totalLength);
    }
}
