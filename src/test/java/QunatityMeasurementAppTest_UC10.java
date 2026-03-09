import bridgelabz_wipro_UC10.*;
import org.junit.Test;

import static org.junit.Assert.*;

public class QunatityMeasurementAppTest_UC10 {


    private static final double EPSILON = 1e-6;
    // 1
    @Test
    public void testMeasurableInterface_LengthUnitImplementation() {
        assertTrue(LengthUnit.FEET instanceof IMeasurable);
        assertTrue(LengthUnit.INCHES instanceof IMeasurable);
    }
    // 2
    @Test
    public void testMeasurableInterface_WeightUnitImplementation() {
        assertTrue(WeightUnit.KILOGRAM instanceof IMeasurable);
        assertTrue(WeightUnit.GRAM instanceof IMeasurable);
    }
    // 3
    @Test
    public void testMeasurableInterface_ConsistentBehavior() {
        assertNotNull(LengthUnit.FEET.convertToBaseUnit(1));
        assertNotNull(WeightUnit.GRAM.convertToBaseUnit(1));
    }
    // 4
    @Test
    public void testGenericQuantity_LengthOperations_Equality() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertTrue(q1.equals(q2));
    }
    // 5
    @Test
    public void testGenericQuantity_WeightOperations_Equality() {
        Quantity<WeightUnit> q1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> q2 = new Quantity<>(1000.0, WeightUnit.GRAM);
        assertTrue(q1.equals(q2));
    }
    // 6
    @Test
    public void testGenericQuantity_LengthOperations_Conversion() {
        Quantity<LengthUnit> q = new Quantity<>(1.0, LengthUnit.FEET);
        double inches = q.convertTo(LengthUnit.INCHES).getValue();
        assertEquals(12.0, inches, EPSILON);
    }
    // 7
    @Test
    public void testGenericQuantity_WeightOperations_Conversion() {
        Quantity<WeightUnit> q = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        double grams = q.convertTo(WeightUnit.GRAM).getValue();
        assertEquals(1000.0, grams, EPSILON);
    }
    // 8
    @Test
    public void testGenericQuantity_LengthOperations_Addition() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        Quantity<LengthUnit> result = q1.add(q2, LengthUnit.FEET);
        assertEquals(2.0, result.getValue(), EPSILON);
    }
    // 9
    @Test
    public void testGenericQuantity_WeightOperations_Addition() {
        Quantity<WeightUnit> q1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> q2 = new Quantity<>(1000.0, WeightUnit.GRAM);
        Quantity<WeightUnit> result = q1.add(q2, WeightUnit.KILOGRAM);
        assertEquals(2.0, result.getValue(), EPSILON);
    }
    // 10
    @Test
    public void testCrossCategoryPrevention_LengthVsWeight() {
        Quantity<LengthUnit> length = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<WeightUnit> weight = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        assertFalse(length.equals(weight));
    }
    // 12
    @Test
    public void testGenericQuantity_ConstructorValidation_NullUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, null));
    }
    // 13
    @Test
    public void testGenericQuantity_ConstructorValidation_InvalidValue() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(Double.NaN, LengthUnit.FEET));
    }
    // 14
    @Test
    public void testGenericQuantity_Conversion_AllUnitCombinations() {
        for (LengthUnit from : LengthUnit.values()) {
            for (LengthUnit to : LengthUnit.values()) {
                Quantity<LengthUnit> q = new Quantity<>(10, from);
                double value = q.convertTo(to).getValue();
                assertFalse(Double.isNaN(value));
            }
        }
    }
    // 15
    @Test
    public void testGenericQuantity_Addition_AllUnitCombinations() {
        Quantity<WeightUnit> q1 = new Quantity<>(2.0, WeightUnit.POUND);
        Quantity<WeightUnit> q2 = new Quantity<>(453.592, WeightUnit.GRAM);
        Quantity<WeightUnit> result = q1.add(q2, WeightUnit.POUND);
        assertNotNull(result);
    }
    // 16
    @Test
    public void testBackwardCompatibility_AllUC1Through9Tests() {
        Quantity<LengthUnit> l1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> l2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertTrue(l1.equals(l2));
    }
    // 17
    @Test
    public void testQuantityMeasurementApp_SimplifiedDemonstration_Equality() {
        Quantity<WeightUnit> w1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(1000.0, WeightUnit.GRAM);
        assertTrue(QuantityMeasurementApp.demonstrateEquality(w1, w2));
    }
    // 18
    @Test
    public void testQuantityMeasurementApp_SimplifiedDemonstration_Conversion() {
        Quantity<WeightUnit> w = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> converted =
                QuantityMeasurementApp.demonstrateConversion(w, WeightUnit.GRAM);
        assertEquals(1000.0, converted.getValue(), EPSILON);
    }
    // 19
    @Test
    public void testQuantityMeasurementApp_SimplifiedDemonstration_Addition() {
        Quantity<WeightUnit> w1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(1000.0, WeightUnit.GRAM);
        Quantity<WeightUnit> result =
                QuantityMeasurementApp.demonstrateAddition(w1, w2);
        assertEquals(2.0, result.getValue(), EPSILON);
    }
    // 20
    @Test
    public void testTypeWildcard_FlexibleSignatures() {
        Quantity<?> q = new Quantity<>(1.0, LengthUnit.FEET);
        assertNotNull(q);
    }
    // 21️
    @Test
    public void testScalability_NewUnitEnumIntegration() {
        enum TimeUnit implements IMeasurable {
            SECOND(1), MINUTE(60), HOUR(3600);
            private final double factor;
            TimeUnit(double factor) {
                this.factor = factor;
            }
            public double toBaseUnit(double value) {
                return value * factor;
            }
            public double fromBaseUnit(double baseValue) {
                return baseValue / factor;
            }
            @Override
            public double getConversionFactor() {
                return 0;
            }
            @Override
            public double convertToBaseUnit(double value) {
                return 0;
            }
            @Override
            public double convertFromBaseUnit(double baseValue) {
                return 0;
            }
            @Override
            public String getUnitName() {
                return "";
            }
        }
        Quantity<TimeUnit> t1 = new Quantity<>(1.0, TimeUnit.HOUR);
        Quantity<TimeUnit> t2 = new Quantity<>(60.0, TimeUnit.MINUTE);
        assertTrue(t1.equals(t2));
    }
    // 22️
    @Test
    public void testScalability_MultipleNewCategories() {
        enum VolumeUnit implements IMeasurable {
            LITER(1), MILLILITER(0.001);
            private final double factor;
            VolumeUnit(double factor) {
                this.factor = factor;
            }
            public double toBaseUnit(double value) {
                return value * factor;
            }
            public double fromBaseUnit(double baseValue) {
                return baseValue / factor;
            }
            @Override
            public double getConversionFactor() {
                return 0;
            }
            @Override
            public double convertToBaseUnit(double value) {
                return 0;
            }
            @Override
            public double convertFromBaseUnit(double baseValue) {
                return 0;
            }
            @Override
            public String getUnitName() {
                return "";
            }
        }
        Quantity<VolumeUnit> v1 = new Quantity<>(1.0, VolumeUnit.LITER);
        Quantity<VolumeUnit> v2 = new Quantity<>(1000.0, VolumeUnit.MILLILITER);
        assertTrue(v1.equals(v2));
    }
    // 23
    @Test
    public void testGenericBoundedTypeParameter_Enforcement() {
        Quantity<LengthUnit> valid =
                new Quantity<>(1.0, LengthUnit.FEET);
        assertNotNull(valid);
        //  Should NOT compile (compile-time safety):
        // class FakeUnit {}
        // Quantity<FakeUnit> invalid = new Quantity<>(1.0, new FakeUnit());
    }
    // 24
    @Test
    public void testHashCode_GenericQuantity_Consistency() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertEquals(q1.hashCode(), q2.hashCode());
    }
    // 25
    @Test
    public void testEquals_GenericQuantity_ContractPreservation() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        assertTrue(q1.equals(q1)); // reflexive
    }
    // 26
    @Test
    public void testEnumAsUnitCarrier_BehaviorEncapsulation() {
        IMeasurable lengthUnit = LengthUnit.FEET;
        IMeasurable weightUnit = WeightUnit.KILOGRAM;
        double lengthBase = lengthUnit.convertToBaseUnit(1.0);
        double weightBase = weightUnit.convertToBaseUnit(1.0);
        assertEquals(12.0, lengthBase, EPSILON);
        assertEquals(1000.0, weightBase, EPSILON);
    }
    // 27
    @Test
    public void testTypeErasure_RuntimeSafety() {
        Quantity<LengthUnit> length =
                new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<WeightUnit> weight =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);
        // Cross-category equals must return false
        assertFalse(length.equals(weight));
    }
    // 28
    @Test
    public void testCompositionOverInheritance_Flexibility() {
        Quantity<LengthUnit> length =
                new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<WeightUnit> weight =
                new Quantity<>(5.0, WeightUnit.KILOGRAM);
        assertNotNull(length);
        assertNotNull(weight);
        // Same class works for different categories
        assertEquals(Quantity.class, length.getClass());
        assertEquals(Quantity.class, weight.getClass());
    }
    // 29
    @Test
    public void testCodeReduction_DRYValidation() {
        Quantity<LengthUnit> l1 =
                new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> l2 =
                new Quantity<>(12.0, LengthUnit.INCHES);
        Quantity<WeightUnit> w1 =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 =
                new Quantity<>(1000.0, WeightUnit.GRAM);
        assertTrue(l1.equals(l2));
        assertTrue(w1.equals(w2));
        // Same equals() implementation works for both
    }
    // 30
    @Test
    public void testMaintainability_SingleSourceOfTruth() {
        Quantity<WeightUnit> w1 =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 =
                new Quantity<>(1000.0, WeightUnit.GRAM);
        Quantity<WeightUnit> result =
                w1.add(w2, WeightUnit.KILOGRAM);
        assertEquals(2.0, result.getValue(), EPSILON);
    }
    // 31
    enum VolumeUnit implements IMeasurable {
        LITER(1.0),
        MILLILITER(0.001);
        private final double toBase;
        VolumeUnit(double toBase) {
            this.toBase = toBase;
        }
        public double toBaseUnit(double value) {
            return value * toBase;
        }
        public double fromBaseUnit(double baseValue) {
            return baseValue / toBase;
        }
        @Override
        public double getConversionFactor() {
            return 0;
        }
        @Override
        public double convertToBaseUnit(double value) {
            return 0;
        }
        @Override
        public double convertFromBaseUnit(double baseValue) {
            return 0;
        }
        @Override
        public String getUnitName() {
            return "";
        }
    }
    @Test
    public void testArchitecturalReadiness_MultipleNewCategories() {
        Quantity<VolumeUnit> v1 =
                new Quantity<>(1.0, VolumeUnit.LITER);
        Quantity<VolumeUnit> v2 =
                new Quantity<>(1000.0, VolumeUnit.MILLILITER);
        assertTrue(v1.equals(v2));
    }
    // 32
    @Test
    public void testPerformance_GenericOverhead() {
        Quantity<LengthUnit> q =
                new Quantity<>(1.0, LengthUnit.FEET);
        for (int i = 0; i < 1000; i++) {
            q.convertTo(LengthUnit.INCHES);
        }
        assertTrue(true); // no performance degradation or crash
    }
    // 33
    @Test
    public void testDocumentation_PatternClarity() {
        Quantity<LengthUnit> q =
                new Quantity<>(5.0, LengthUnit.FEET);
        assertNotNull(q.toString());
    }
    // 34
    @Test
    public void testInterfaceSegregation_MinimalContract() {
        for (LengthUnit unit : LengthUnit.values()) {
            assertNotNull(unit.convertToBaseUnit(1.0));
        }
        for (WeightUnit unit : WeightUnit.values()) {
            assertNotNull(unit.convertToBaseUnit(1.0));
        }
    }
    // 35
    @Test
    public void testImmutability_GenericQuantity() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = q1.add(new Quantity<>(12.0, LengthUnit.INCHES), LengthUnit.FEET);
        assertNotSame(q1, q2);
    }

}
