package bridgelabz_wipro_UC13;

import java.util.Objects;
import java.util.function.DoubleBinaryOperator;

public class Quantity <U extends IMeasurable> {
    private final double value;
    private final U unit;
    public Quantity(double value, U unit) {
        if (unit == null)
            throw new IllegalArgumentException("Unit cannot be null");
        if (!Double.isFinite(value))
            throw new IllegalArgumentException("Value must be finite");
        this.value = value;
        this.unit = unit;
    }
    public double getValue() {
        return value;
    }
    public U getUnit() {
        return unit;
    }
    // UC13 - Centralized ArithmeticOperation Enum (Lambda)
    private enum ArithmeticOperation {
        ADD((a, b) -> a + b),
        SUBTRACT((a, b) -> a - b),
        DIVIDE((a, b) -> {
            if (b == 0.0)
                throw new ArithmeticException("Divide by zero");
            return a / b;
        });
        private final DoubleBinaryOperator operator;
        ArithmeticOperation(DoubleBinaryOperator operator) {
            this.operator = operator;
        }
        public double compute(double a, double b) {
            return operator.applyAsDouble(a, b);
        }
    }
    // Validation Helper (DRY)
    private void validateArithmeticOperands(
            Quantity<U> other,
            U targetUnit,
            boolean targetUnitRequired) {
        if (other == null)
            throw new IllegalArgumentException("Other quantity cannot be null");
        if (!unit.getMeasurementType().equals(other.unit.getMeasurementType()))
            throw new IllegalArgumentException("Incompatible unit categories");
        if (!Double.isFinite(other.value))
            throw new IllegalArgumentException("Value must be finite");
        if (targetUnitRequired && targetUnit == null)
            throw new IllegalArgumentException("Target unit required");
    }
    // Core DRY Arithmetic Method
    private double performArithmetic(
            Quantity<U> other,
            ArithmeticOperation operation) {
        double thisBase = unit.toBaseUnit(this.value);
        double otherBase = other.unit.toBaseUnit(other.value);
        return operation.compute(thisBase, otherBase);
    }
    // ADD
    public Quantity<U> add(Quantity<U> other) {
        return add(other, this.unit);
    }
    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);
        double baseResult = performArithmetic(other, ArithmeticOperation.ADD);
        double finalValue = targetUnit.fromBaseUnit(baseResult);
        return new Quantity<>(round(finalValue), targetUnit);
    }
    // SUBTRACT
    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, this.unit);
    }
    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);
        double baseResult = performArithmetic(other, ArithmeticOperation.SUBTRACT);
        double finalValue = targetUnit.fromBaseUnit(baseResult);
        return new Quantity<>(finalValue, targetUnit);
    }
    // DIVIDE
    public double divide(Quantity<U> other) {
        validateArithmeticOperands(other, null, false);
        return performArithmetic(other, ArithmeticOperation.DIVIDE);
    }
    // equals & toString
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Quantity<?> other)) return false;
        if (!unit.getMeasurementType().equals(other.unit.getMeasurementType()))
            return false;
        double thisBase = unit.toBaseUnit(value);
        double otherBase = other.unit.toBaseUnit(other.value);
        return Math.abs(thisBase - otherBase) < 0.0001;
    }
    @Override
    public int hashCode() {
        return Objects.hash(unit.getMeasurementType(), unit.toBaseUnit(value));
    }
    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
    private double round(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }
}