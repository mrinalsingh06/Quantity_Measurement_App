package bridgelabz_wipro_UC14;

import java.util.Objects;
import java.util.function.DoubleBinaryOperator;

public class Quantity <U extends IMeasurable> {

    private final double value;
    private final U unit;
    private static final double EPSILON = 0.0001;

    public Quantity(double value, U unit) {
        if(unit == null){
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }
    public double getValue() {
        return value;
    }
    public U getUnit() {
        return unit;
    }
    private double round(double val) {
        return Math.round(val * 100.0) / 100.0;
    }
    private Quantity<U> performArithmetic(
            Quantity<U> other,
            ArithmeticOperation operation) {
        unit.validateOperationSupport(operation.name());
        other.unit.validateOperationSupport(operation.name());
        if (!unit.getClass().equals(other.unit.getClass()))
            throw new IllegalArgumentException("Different categories");
        double base1 = unit.convertToBaseUnit(this.value);
        double base2 = other.unit.convertToBaseUnit(other.value);
        double resultBase = operation.compute(base1, base2);
        double finalValue = unit.convertFromBaseUnit(resultBase);
        return new Quantity<>(round(finalValue), unit);
    }

    public Quantity<U> add(Quantity<U> other) {
        return performArithmetic(other, ArithmeticOperation.ADD);
    }

    public Quantity<U> subtract(Quantity<U> other) {
        return performArithmetic(other, ArithmeticOperation.SUBTRACT);
    }

    public Quantity<U> divide(Quantity<U> other) {
        return performArithmetic(other, ArithmeticOperation.DIVIDE);
    }

    public <T extends IMeasurable> Quantity<T> convertTo(T targetUnit) {
        if (!unit.getClass().equals(targetUnit.getClass()))
            throw new IllegalArgumentException("Different categories");
        double base = unit.convertToBaseUnit(value);
        double converted = targetUnit.convertFromBaseUnit(base);
        return new Quantity<>(round(converted), targetUnit);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Quantity<?> other))
            return false;
        if (!unit.getClass().equals(other.unit.getClass()))
            return false;
        double base1 = unit.convertToBaseUnit(value);
        double base2 = other.unit.convertToBaseUnit(other.value);
        return Math.abs(base1 - base2) < EPSILON;
    }

    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }

}