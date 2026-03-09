import bridgelabz_wipro_UC14.*;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuantityMeasurementAppTest_UC14 {

    private static final double EPSILON = 0.0001;

    // 1
    @Test
    public void testTemperatureEquality_CelsiusToCelsius_SameValue() {
        assertTrue(new Quantity<>(0.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(0.0, TemperatureUnit.CELSIUS)));
    }
    // 2
    @Test
    public void testTemperatureEquality_FahrenheitToFahrenheit_SameValue() {
        assertTrue(new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)
                .equals(new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)));
    }
    // 3
    @Test
    public void testTemperatureEquality_CelsiusToFahrenheit_0Celsius32Fahrenheit() {
        assertTrue(new Quantity<>(0.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)));
    }
    // 4
    @Test
    public void testTemperatureEquality_CelsiusToFahrenheit_100Celsius212Fahrenheit() {
        assertTrue(new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(212.0, TemperatureUnit.FAHRENHEIT)));
    }
    // 5
    @Test
    public void testTemperatureEquality_CelsiusToFahrenheit_Negative40Equal() {
        assertTrue(new Quantity<>(-40.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(-40.0, TemperatureUnit.FAHRENHEIT)));
    }
    // 6
    @Test
    public void testTemperatureEquality_SymmetricProperty() {
        Quantity<TemperatureUnit> a = new Quantity<>(0.0, TemperatureUnit.CELSIUS);
        Quantity<TemperatureUnit> b = new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT);
        assertTrue(a.equals(b));
        assertTrue(b.equals(a));
    }
    // 7
    @Test
    public void testTemperatureEquality_ReflexiveProperty() {
        Quantity<TemperatureUnit> a = new Quantity<>(25.0, TemperatureUnit.CELSIUS);
        assertTrue(a.equals(a));
    }
    // 8
    @Test
    public void testTemperatureConversion_CelsiusToFahrenheit_VariousValues() {
        assertEquals(122.0,
                new Quantity<>(50.0, TemperatureUnit.CELSIUS)
                        .convertTo(TemperatureUnit.FAHRENHEIT).getValue(), EPSILON);
        assertEquals(-4.0,
                new Quantity<>(-20.0, TemperatureUnit.CELSIUS)
                        .convertTo(TemperatureUnit.FAHRENHEIT).getValue(), EPSILON);
    }
    // 9
    @Test
    public void testTemperatureConversion_FahrenheitToCelsius_VariousValues() {
        assertEquals(0.0,
                new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)
                        .convertTo(TemperatureUnit.CELSIUS).getValue(), EPSILON);
    }
    // 10
    @Test
    public void testTemperatureConversion_RoundTrip_PreservesValue() {
        Quantity<TemperatureUnit> original =
                new Quantity<>(37.0, TemperatureUnit.CELSIUS);
        Quantity<TemperatureUnit> roundTrip =
                original.convertTo(TemperatureUnit.FAHRENHEIT)
                        .convertTo(TemperatureUnit.CELSIUS);
        assertEquals(original.getValue(), roundTrip.getValue(), EPSILON);
    }
    // 11
    @Test
    public void testTemperatureConversion_SameUnit() {
        Quantity<TemperatureUnit> q =
                new Quantity<>(10.0, TemperatureUnit.CELSIUS);
        assertEquals(10.0, q.convertTo(TemperatureUnit.CELSIUS).getValue(), EPSILON);
    }
    // 12
    @Test
    public void testTemperatureConversion_ZeroValue() {
        assertEquals(32.0,
                new Quantity<>(0.0, TemperatureUnit.CELSIUS)
                        .convertTo(TemperatureUnit.FAHRENHEIT).getValue(), EPSILON);
    }
    // 13
    @Test
    public void testTemperatureConversion_NegativeValues() {
        assertEquals(-40.0,
                new Quantity<>(-40.0, TemperatureUnit.CELSIUS)
                        .convertTo(TemperatureUnit.FAHRENHEIT).getValue(), EPSILON);
    }
    // 14
    @Test
    public void testTemperatureConversion_LargeValues() {
        assertEquals(1832.0,
                new Quantity<>(1000.0, TemperatureUnit.CELSIUS)
                        .convertTo(TemperatureUnit.FAHRENHEIT).getValue(), EPSILON);
    }
    // 15
    @Test(expected = UnsupportedOperationException.class)
    public void testTemperatureUnsupportedOperation_Add() {
        new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                .add(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
    }
    // 16
    @Test(expected = UnsupportedOperationException.class)
    public void testTemperatureUnsupportedOperation_Subtract() {
        new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                .subtract(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
    }
    // 17
    @Test(expected = UnsupportedOperationException.class)
    public void testTemperatureUnsupportedOperation_Divide() {
        new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                .divide(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
    }
    // 18
    @Test
    public void testTemperatureUnsupportedOperation_ErrorMessage() {
        try {
            new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                    .add(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
            fail();
        } catch (UnsupportedOperationException e) {
            assertTrue(e.getMessage().toLowerCase().contains("not support"));
        }
    }
    // 19
    @Test
    public void testTemperatureVsLengthIncompatibility() {
        assertFalse(new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(100.0, LengthUnit.FEET)));
    }
    // 20
    @Test
    public void testTemperatureVsWeightIncompatibility() {
        assertFalse(new Quantity<>(50.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(50.0, WeightUnit.KILOGRAM)));
    }
    // 21
    @Test
    public void testTemperatureVsVolumeIncompatibility() {
        assertFalse(new Quantity<>(25.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(25.0, VolumeUnit.LITRE)));
    }
    // 22
    @Test
    public void testOperationSupportMethods_TemperatureUnitAddition() {
        assertFalse(TemperatureUnit.CELSIUS.supportsAddition());
    }
    // 23
    @Test
    public void testOperationSupportMethods_TemperatureUnitDivision() {
        assertFalse(TemperatureUnit.FAHRENHEIT.supportsDivision());
    }
    // 24
    @Test
    public void testOperationSupportMethods_LengthUnitAddition() {
        assertTrue(LengthUnit.FEET.supportsAddition());
    }
    // 25
    @Test
    public void testOperationSupportMethods_WeightUnitDivision() {
        assertTrue(WeightUnit.KILOGRAM.supportsDivision());
    }
    // 26
    @Test
    public void testIMeasurableInterface_Evolution_BackwardCompatible() {
        assertTrue(LengthUnit.FEET.supportsAddition());
        assertTrue(WeightUnit.GRAM.supportsDivision());
    }
    // 27
    @Test
    public void testTemperatureUnit_NonLinearConversion() {
        assertNotEquals(
                new Quantity<>(10.0, TemperatureUnit.CELSIUS)
                        .convertTo(TemperatureUnit.FAHRENHEIT).getValue(),
                10.0 * 9 / 5,
                EPSILON
        );
    }
    // 28
    @Test
    public void testTemperatureUnit_AllConstants() {
        assertNotNull(TemperatureUnit.CELSIUS);
        assertNotNull(TemperatureUnit.FAHRENHEIT);
        assertNotNull(TemperatureUnit.KELVIN);
    }
    // 29
    @Test
    public void testTemperatureUnit_NameMethod() {
        assertEquals("CELSIUS", TemperatureUnit.CELSIUS.getUnitName());
    }
    // 30
   /* @Test
    public void testTemperatureUnit_ConversionFactor() {
        assertEquals(1.0, TemperatureUnit.CELSIUS.getConversionFactor(), EPSILON);
    }*/
    // 31
    @Test(expected = IllegalArgumentException.class)
    public void testTemperatureNullUnitValidation() {
        new Quantity<>(100.0, null);
    }
    // 32
    @Test
    public void testTemperatureNullOperandValidation_InComparison() {
        assertFalse(new Quantity<>(0.0, TemperatureUnit.CELSIUS).equals(null));
    }
    // 33
    @Test
    public void testTemperatureDifferentValuesInequality() {
        assertFalse(new Quantity<>(50.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(100.0, TemperatureUnit.CELSIUS)));
    }
    // 34
    @Test
    public void testTemperatureBackwardCompatibility_UC1_Through_UC13() {
        assertEquals(new Quantity<>(5.0, LengthUnit.FEET),
                new Quantity<>(3.0, LengthUnit.FEET)
                        .add(new Quantity<>(2.0, LengthUnit.FEET)));
    }
    // 35
    @Test
    public void testTemperatureConversionPrecision_Epsilon() {
        Quantity<TemperatureUnit> a =
                new Quantity<>(0.0000001, TemperatureUnit.CELSIUS);
        Quantity<TemperatureUnit> b =
                new Quantity<>(32.00000018, TemperatureUnit.FAHRENHEIT);
        assertTrue(a.equals(b));
    }
    // 36
    @Test
    public void testTemperatureConversionEdgeCase_VerySmallDifference() {
        Quantity<TemperatureUnit> a =
                new Quantity<>(0.0, TemperatureUnit.CELSIUS);
        Quantity<TemperatureUnit> b =
                new Quantity<>(32.00000001, TemperatureUnit.FAHRENHEIT);
        assertTrue(a.equals(b));
    }
    // 37
    @Test
    public void testTemperatureEnumImplementsIMeasurable() {
        assertTrue(IMeasurable.class.isAssignableFrom(TemperatureUnit.class));
    }
    // 38
    @Test
    public void testTemperatureDefaultMethodInheritance() {
        assertTrue(LengthUnit.FEET.supportsAddition());
        assertTrue(WeightUnit.GRAM.supportsDivision());
    }
    // 39
    @Test(expected = UnsupportedOperationException.class)
    public void testTemperatureCrossUnitAdditionAttempt() {
        new Quantity<>(0.0, TemperatureUnit.CELSIUS)
                .add(new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT));
    }
    // 40
    @Test(expected = UnsupportedOperationException.class)
    public void testTemperatureValidateOperationSupport_MethodBehavior() {
        TemperatureUnit.CELSIUS.validateOperationSupport("addition");
    }
    // 41
    @Test
    public void testTemperatureIntegrationWithGenericQuantity() {
        Quantity<TemperatureUnit> q =
                new Quantity<>(25.0, TemperatureUnit.CELSIUS);
        assertEquals(77.0,
                q.convertTo(TemperatureUnit.FAHRENHEIT).getValue(),
                EPSILON);
    }
}
