package bridgelabz_wipro_UC13;

public interface IMeasurable {
    // Returns conversion factor relative to base unit
//    double getConversionFactor();
//
//    // Converts given value to base unit
//    double convertToBaseUnit(double value);
//
//    // Converts from base unit to this unit
//    double convertFromBaseUnit(double baseValue);
//
//    // Returns readable unit name
//    String getUnitName();

    double toBaseUnit(double value);
    double fromBaseUnit(double baseValue);
    Class<?> getMeasurementType();

}
