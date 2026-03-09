package UC15;

import UC15.*;

import java.util.function.DoubleBinaryOperator;

public class QuantityMeasurementServiceImpl implements IQuantityMeasurementService {

    private IQuantityMeasurementRepository repository;

    public QuantityMeasurementServiceImpl(IQuantityMeasurementRepository repository) {
        this.repository = repository;
    }

    /**
     * Enum for Quantity Measurement Operations
     */
    private enum Operation {
        COMPARISON, CONVERSION, ARITHMETIC
    }

    /**
     * Enum for arithmetic operations
     */
    private enum ArithmeticOperation {

        ADDITION((a, b) -> a + b),
        SUBTRACTION((a, b) -> a - b),
        DIVISION((a, b) -> a / b);

        private final DoubleBinaryOperator operator;

        ArithmeticOperation(DoubleBinaryOperator operator) {
            this.operator = operator;
        }

        public double apply(double a, double b) {
            return operator.applyAsDouble(a, b);
        }
    }

    /**
     * Compare two quantities
     */
    @Override
    public boolean compare(QuantityDTO thisQuantityDTO, QuantityDTO thatQuantityDTO) {

        QuantityModel<IMeasurable> thisModel = getQuantityModel(thisQuantityDTO);
        QuantityModel<IMeasurable> thatModel = getQuantityModel(thatQuantityDTO);

        boolean result = compare(thisModel, thatModel);

        return result;
    }

    /**
     * Internal compare method
     */
    private <U extends IMeasurable> boolean compare(
            QuantityModel<U> q1,
            QuantityModel<U> q2) {

        double base1 = q1.getUnit().convertToBaseUnit(q1.getValue());
        double base2 = q2.getUnit().convertToBaseUnit(q2.getValue());

        return Double.compare(base1, base2) == 0;
    }

    /**
     * Convert quantity
     */
    @Override
    public QuantityDTO convert(QuantityDTO thisQuantityDTO,
                               QuantityDTO thatQuantityDTO) {

        QuantityModel<IMeasurable> thisModel = getQuantityModel(thisQuantityDTO);
        QuantityModel<IMeasurable> thatModel = getQuantityModel(thatQuantityDTO);

        double convertedValue =
                convertTo(thisModel, thatModel.getUnit());

        return new QuantityDTO(convertedValue, thatQuantityDTO.getUnit());
    }

    /**
     * Generic conversion method
     */
    private <U extends IMeasurable> double convertTo(
            QuantityModel<U> quantity,
            U targetUnit) {

        double baseValue =
                quantity.getUnit().convertToBaseUnit(quantity.getValue());

        return targetUnit.convertFromBaseUnit(baseValue);
    }

    /**
     * Temperature conversion method
     */
    private <U extends IMeasurable> double convertTemperatureUnit(
            double value,
            U thisUnit,
            U thatUnit) {

        if (!(thisUnit instanceof QuantityDTO.TemperatureUnit)
                || !(thatUnit instanceof QuantityDTO.TemperatureUnit)) {

            throw new IllegalArgumentException("Invalid temperature units");
        }

        QuantityDTO.TemperatureUnit from =
                (QuantityDTO.TemperatureUnit) thisUnit;

        QuantityDTO.TemperatureUnit to =
                (QuantityDTO.TemperatureUnit) thatUnit;

        if (from == QuantityDTO.TemperatureUnit.CELSIUS &&
                to == QuantityDTO.TemperatureUnit.FAHRENHEIT)
            return (value * 9 / 5) + 32;

        if (from == QuantityDTO.TemperatureUnit.FAHRENHEIT &&
                to == QuantityDTO.TemperatureUnit.CELSIUS)
            return (value - 32) * 5 / 9;

        return value;
    }

    /**
     * Add quantities
     */
    @Override
    public QuantityDTO add(QuantityDTO thisQuantityDTO,
                           QuantityDTO thatQuantityDTO) {

        double result = performArithmetic(
                thisQuantityDTO,
                thatQuantityDTO,
                null,
                ArithmeticOperation.ADDITION);

        return new QuantityDTO(result, thisQuantityDTO.getUnit());
    }

    @Override
    public QuantityDTO add(QuantityDTO thisQuantityDTO,
                           QuantityDTO thatQuantityDTO,
                           QuantityDTO targetUnitDTO) {

        double result = performArithmetic(
                thisQuantityDTO,
                thatQuantityDTO,
                targetUnitDTO,
                ArithmeticOperation.ADDITION);

        return new QuantityDTO(result, targetUnitDTO.getUnit());
    }

    /**
     * Subtract quantities
     */
    @Override
    public QuantityDTO subtract(QuantityDTO thisQuantityDTO,
                                QuantityDTO thatQuantityDTO) {

        double result = performArithmetic(
                thisQuantityDTO,
                thatQuantityDTO,
                null,
                ArithmeticOperation.SUBTRACTION);

        return new QuantityDTO(result, thisQuantityDTO.getUnit());
    }

    @Override
    public QuantityDTO subtract(QuantityDTO thisQuantityDTO,
                                QuantityDTO thatQuantityDTO,
                                QuantityDTO targetUnitDTO) {

        double result = performArithmetic(
                thisQuantityDTO,
                thatQuantityDTO,
                targetUnitDTO,
                ArithmeticOperation.SUBTRACTION);

        return new QuantityDTO(result, targetUnitDTO.getUnit());
    }

    /**
     * Divide quantities
     */
    @Override
    public double divide(QuantityDTO thisQuantityDTO,
                         QuantityDTO thatQuantityDTO) {

        return performArithmetic(
                thisQuantityDTO,
                thatQuantityDTO,
                null,
                ArithmeticOperation.DIVISION);
    }

    /**
     * Convert DTO to QuantityModel
     */
    private QuantityModel<IMeasurable> getQuantityModel(
            QuantityDTO quantity) {

        if (quantity == null)
            throw new IllegalArgumentException("Quantity cannot be null");

        return new QuantityModel<>(
                quantity.getValue(),
                quantity.getUnit());
    }

    /**
     * Validate arithmetic operands
     */
    private <U extends IMeasurable> void validateArithmeticOperands(
            QuantityModel<U> q1,
            QuantityModel<U> q2,
            U targetUnit,
            boolean targetRequired) {

        if (q1 == null || q2 == null)
            throw new IllegalArgumentException("Operands cannot be null");

        if (targetRequired && targetUnit == null)
            throw new IllegalArgumentException("Target unit required");
    }

    /**
     * Perform arithmetic operation
     */
    private <U extends IMeasurable> double performArithmetic(
            QuantityDTO thisDTO,
            QuantityDTO thatDTO,
            QuantityDTO targetDTO,
            ArithmeticOperation operation) {

        QuantityModel<IMeasurable> q1 = getQuantityModel(thisDTO);
        QuantityModel<IMeasurable> q2 = getQuantityModel(thatDTO);

        double base1 =
                q1.getUnit().convertToBaseUnit(q1.getValue());

        double base2 =
                q2.getUnit().convertToBaseUnit(q2.getValue());

        double result =
                operation.apply(base1, base2);

        if (targetDTO == null)
            return result;

        return targetDTO.getUnit()
                .convertFromBaseUnit(result);
    }
}