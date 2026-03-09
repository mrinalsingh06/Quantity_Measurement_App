package bridgelabz_wipro_UC14;

public class QuantityMeasurementApp {

    public static void main(String[] args) {

        System.out.println("=== Temperature Demonstration ===");
        System.out.println(new Quantity<>(0.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)));
        System.out.println(new Quantity<>(273.15, TemperatureUnit.KELVIN)
                .equals(new Quantity<>(0.0, TemperatureUnit.CELSIUS)));
        System.out.println(new Quantity<>(212.0, TemperatureUnit.FAHRENHEIT)
                .equals(new Quantity<>(100.0, TemperatureUnit.CELSIUS)));
        System.out.println(new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(373.15, TemperatureUnit.KELVIN)));
        System.out.println(new Quantity<>(50.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(122.0, TemperatureUnit.FAHRENHEIT)));
        System.out.println(new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                .convertTo(TemperatureUnit.FAHRENHEIT));
        System.out.println(new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)
                .convertTo(TemperatureUnit.CELSIUS));
        System.out.println(new Quantity<>(273.15, TemperatureUnit.KELVIN)
                .convertTo(TemperatureUnit.CELSIUS));
        System.out.println(new Quantity<>(0.0, TemperatureUnit.CELSIUS)
                .convertTo(TemperatureUnit.KELVIN));
        System.out.println(new Quantity<>(-40.0, TemperatureUnit.CELSIUS)
                .convertTo(TemperatureUnit.FAHRENHEIT));
        try {
            new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                    .add(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
        } catch (Exception e) {
            System.out.println("Addition not supported");
        }
        try {
            new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                    .subtract(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
        } catch (Exception e) {
            System.out.println("Subtraction not supported");
        }
        try {
            new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                    .divide(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
        } catch (Exception e) {
            System.out.println("Division not supported");
        }
        System.out.println(new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(100.0, LengthUnit.FEET)));
        System.out.println(new Quantity<>(50.0, TemperatureUnit.CELSIUS)
                .equals(new Quantity<>(50.0, WeightUnit.KILOGRAM)));

    }
}
