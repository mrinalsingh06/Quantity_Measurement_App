package bridgelabz_wipro_UC15;

public interface IMeasurable {

    // Converts given value to base unit
    double convertToBaseUnit(double value);

    // Converts from base unit to this unit
    double convertFromBaseUnit(double baseValue);

    Class<?> getMeasurementType();

    // Returns readable unit name
    String getUnitName();

    // UC14: Capability-based arithmetic support
    default boolean supportsAddition() {
        return true;
    }
    default boolean supportsSubtraction() {
        return true;
    }
    default boolean supportsDivision() {
        return true;
    }
    default void validateOperationSupport(String operation) {
        switch (operation.toLowerCase()) {
            case "add":
            case "addition":
                if (!supportsAddition())
                    throw new UnsupportedOperationException("Addition not supported for this unit");
                break;
            case "subtract":
                if (!supportsSubtraction())
                    throw new UnsupportedOperationException("Subtraction not supported for this unit");
                break;
            case "divide":
                if (!supportsDivision())
                    throw new UnsupportedOperationException("Division not supported for this unit");
                break;
        }
    }

}
