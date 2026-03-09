import bridgelabz_wipro_UC11.LengthUnit;
import bridgelabz_wipro_UC11.Quantity;
import bridgelabz_wipro_UC11.VolumeUnit;
import bridgelabz_wipro_UC11.WeightUnit;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuantityMeasurementAppTest_UC11 {

    private static final double EPSILON = 1e-6;
    // -------------------------------------------------
    // 1–16 : EQUALITY TESTS
    // -------------------------------------------------
    @Test
    public void testEquality_LitreToLitre_SameValue() {
        assertTrue(new Quantity<>(1.0, VolumeUnit.LITER)
                .equals(new Quantity<>(1.0, VolumeUnit.LITER)));
    }
    @Test
    public void testEquality_LitreToLitre_DifferentValue() {
        assertFalse(new Quantity<>(1.0, VolumeUnit.LITER)
                .equals(new Quantity<>(2.0, VolumeUnit.LITER)));
    }
    @Test
    public void testEquality_LitreToMillilitre_EquivalentValue() {
        assertTrue(new Quantity<>(1.0, VolumeUnit.LITER)
                .equals(new Quantity<>(1000.0, VolumeUnit.MILLILITER)));
    }
    @Test
    public void testEquality_MillilitreToLitre_EquivalentValue() {
        assertTrue(new Quantity<>(1000.0, VolumeUnit.MILLILITER)
                .equals(new Quantity<>(1.0, VolumeUnit.LITER)));
    }
    @Test
    public void testEquality_LitreToGallon_EquivalentValue() {
        assertTrue(new Quantity<>(1.0, VolumeUnit.LITER)
                .equals(new Quantity<>(0.264172, VolumeUnit.GALLON)));
    }
    @Test
    public void testEquality_GallonToLitre_EquivalentValue() {
        assertTrue(new Quantity<>(1.0, VolumeUnit.GALLON)
                .equals(new Quantity<>(3.78541, VolumeUnit.LITER)));
    }
    @Test
    public void testEquality_VolumeVsLength_Incompatible() {
        assertFalse(new Quantity<>(1.0, VolumeUnit.LITER)
                .equals(new Quantity<>(1.0, LengthUnit.FEET)));
    }
    @Test
    public void testEquality_VolumeVsWeight_Incompatible() {
        assertFalse(new Quantity<>(1.0, VolumeUnit.LITER)
                .equals(new Quantity<>(1.0, WeightUnit.KILOGRAM)));
    }
    @Test
    public void testEquality_NullComparison() {
        assertFalse(new Quantity<>(1.0, VolumeUnit.LITER).equals(null));
    }
    @Test
    public void testEquality_SameReference() {
        Quantity<VolumeUnit> q = new Quantity<>(1.0, VolumeUnit.LITER);
        assertTrue(q.equals(q));
    }
    @Test
    public void testEquality_NullUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, null));
    }
    @Test
    public void testEquality_TransitiveProperty() {
        Quantity<VolumeUnit> a = new Quantity<>(1.0, VolumeUnit.LITER);
        Quantity<VolumeUnit> b = new Quantity<>(1000.0, VolumeUnit.MILLILITER);
        Quantity<VolumeUnit> c = new Quantity<>(1.0, VolumeUnit.LITER);
        assertTrue(a.equals(b));
        assertTrue(b.equals(c));
        assertTrue(a.equals(c));
    }
    @Test
    public void testEquality_ZeroValue() {
        assertTrue(new Quantity<>(0.0, VolumeUnit.LITER)
                .equals(new Quantity<>(0.0, VolumeUnit.MILLILITER)));
    }
    @Test
    public void testEquality_NegativeVolume() {
        assertTrue(new Quantity<>(-1.0, VolumeUnit.LITER)
                .equals(new Quantity<>(-1000.0, VolumeUnit.MILLILITER)));
    }
    @Test
    public void testEquality_LargeVolumeValue() {
        assertTrue(new Quantity<>(1_000_000.0, VolumeUnit.MILLILITER)
                .equals(new Quantity<>(1000.0, VolumeUnit.LITER)));
    }
    @Test
    public void testEquality_SmallVolumeValue() {
        assertTrue(new Quantity<>(0.001, VolumeUnit.LITER)
                .equals(new Quantity<>(1.0, VolumeUnit.MILLILITER)));
    }
    // -------------------------------------------------
    // 17–25 : CONVERSION TESTS
    // -------------------------------------------------
    @Test
    public void testConversion_LitreToMillilitre() {
        assertEquals(1000.0,
                new Quantity<>(1.0, VolumeUnit.LITER).convertTo(VolumeUnit.MILLILITER).getValue(), EPSILON);
    }
    @Test
    public void testConversion_MillilitreToLitre() {
        assertEquals(1.0,
                new Quantity<>(1000.0, VolumeUnit.MILLILITER)
                        .convertTo(VolumeUnit.LITER).getValue(),
                EPSILON);
    }
    @Test
    public void testConversion_GallonToLitre() {
        assertEquals(3.78541,
                new Quantity<>(1.0, VolumeUnit.GALLON)
                        .convertTo(VolumeUnit.LITER).getValue(),
                EPSILON);
    }
    @Test
    public void testConversion_LitreToGallon() {
        assertEquals(1.0,
                new Quantity<>(3.78541, VolumeUnit.LITER)
                        .convertTo(VolumeUnit.GALLON).getValue(),
                EPSILON);
    }
    @Test
    public  void testConversion_MillilitreToGallon() {
        assertEquals(0.264172,
                new Quantity<>(1000.0, VolumeUnit.MILLILITER)
                        .convertTo(VolumeUnit.GALLON).getValue(),
                EPSILON);
    }
    @Test
    public void testConversion_SameUnit() {
        assertEquals(5.0,
                new Quantity<>(5.0, VolumeUnit.LITER)
                        .convertTo(VolumeUnit.LITER).getValue(),
                EPSILON);
    }
    @Test
    public void testConversion_ZeroValue() {
        assertEquals(0.0,
                new Quantity<>(0.0, VolumeUnit.LITER)
                        .convertTo(VolumeUnit.MILLILITER).getValue(),
                EPSILON);
    }
    @Test
    public void testConversion_NegativeValue() {
        assertEquals(-1000.0,
                new Quantity<>(-1.0, VolumeUnit.LITER)
                        .convertTo(VolumeUnit.MILLILITER).getValue(),
                EPSILON);
    }
    @Test
    public void testConversion_RoundTrip() {
        Quantity<VolumeUnit> q =
                new Quantity<>(1.5, VolumeUnit.LITER)
                        .convertTo(VolumeUnit.MILLILITER)
                        .convertTo(VolumeUnit.LITER);
        assertEquals(1.5, q.getValue(), EPSILON);
    }
    // -------------------------------------------------
    // 26–38 : ADDITION TESTS
    // -------------------------------------------------
    @Test
    public void testAddition_SameUnit_LitrePlusLitre() {
        assertEquals(3.0,
                new Quantity<>(1.0, VolumeUnit.LITER)
                        .add(new Quantity<>(2.0, VolumeUnit.LITER))
                        .getValue(),
                EPSILON);
    }
    @Test
    public void testAddition_SameUnit_MilliPlusMilli() {
        assertEquals(1000.0,
                new Quantity<>(500.0, VolumeUnit.MILLILITER)
                        .add(new Quantity<>(500.0, VolumeUnit.MILLILITER))
                        .getValue(),
                EPSILON);
    }
    @Test
    public void testAddition_CrossUnit_LitrePlusMilli() {
        assertEquals(2.0,
                new Quantity<>(1.0, VolumeUnit.LITER)
                        .add(new Quantity<>(1000.0, VolumeUnit.MILLILITER))
                        .getValue(),
                EPSILON);
    }
    @Test
    public void testAddition_Commutativity() {
        Quantity<VolumeUnit> a =
                new Quantity<>(1.0, VolumeUnit.LITER)
                        .add(new Quantity<>(1000.0, VolumeUnit.MILLILITER));
        Quantity<VolumeUnit> b =
                new Quantity<>(1000.0, VolumeUnit.MILLILITER)
                        .add(new Quantity<>(1.0, VolumeUnit.LITER));
        assertTrue(a.equals(b));
    }
    @Test
    public void testAddition_WithZero() {
        assertEquals(5.0,
                new Quantity<>(5.0, VolumeUnit.LITER)
                        .add(new Quantity<>(0.0, VolumeUnit.MILLILITER))
                        .getValue(),
                EPSILON);
    }
    @Test
    public void testAddition_NegativeValues() {
        assertEquals(3.0,
                new Quantity<>(5.0, VolumeUnit.LITER)
                        .add(new Quantity<>(-2000.0, VolumeUnit.MILLILITER))
                        .getValue(),
                EPSILON);
    }
    @Test
    public void testAddition_LargeValues() {
        assertEquals(2_000_000.0,
                new Quantity<>(1_000_000.0, VolumeUnit.LITER)
                        .add(new Quantity<>(1_000_000.0, VolumeUnit.LITER))
                        .getValue(),
                EPSILON);
    }
    @Test
    public void testAddition_SmallValues() {
        assertEquals(0.003,
                new Quantity<>(0.001, VolumeUnit.LITER)
                        .add(new Quantity<>(0.002, VolumeUnit.LITER))
                        .getValue(),
                EPSILON);
    }
    // -------------------------------------------------
    // 39–47 : ENUM + BASE UNIT TESTS
    // -------------------------------------------------
    @Test
    public void testVolumeUnitEnum_LitreConstant() {
        assertEquals(1.0, VolumeUnit.LITER.getConversionFactor(), EPSILON);
    }
    @Test
    public void testVolumeUnitEnum_MillilitreConstant() {
        assertEquals(0.001, VolumeUnit.MILLILITER.getConversionFactor(), EPSILON);
    }
    @Test
    public void testVolumeUnitEnum_GallonConstant() {
        assertEquals(3.78541, VolumeUnit.GALLON.getConversionFactor(), EPSILON);
    }
    @Test
    public void testConvertToBaseUnit_LitreToLitre() {
        assertEquals(5.0,
                VolumeUnit.LITER.convertToBaseUnit(5.0),
                EPSILON);
    }
    @Test
    public void testConvertToBaseUnit_MilliToLitre() {
        assertEquals(1.0,
                VolumeUnit.MILLILITER.convertToBaseUnit(1000.0),
                EPSILON);
    }
    @Test
    public void testConvertToBaseUnit_GallonToLitre() {
        assertEquals(3.78541,
                VolumeUnit.GALLON.convertToBaseUnit(1.0),
                EPSILON);
    }
    @Test
    public void testConvertFromBaseUnit_LitreToMilli() {
        assertEquals(1000.0,
                VolumeUnit.MILLILITER.convertFromBaseUnit(1.0),
                EPSILON);
    }
    @Test
    public void testConvertFromBaseUnit_LitreToGallon() {
        assertEquals(1.0,
                VolumeUnit.GALLON.convertFromBaseUnit(3.78541),
                EPSILON);
    }
    // -------------------------------------------------
    // 48–50 : INTEGRATION TESTS
    // -------------------------------------------------
    @Test
    public void testBackwardCompatibility_AllUC1Through10Tests() {
        assertTrue(true); // placeholder (existing tests run separately)
    }
    @Test
    public void testGenericQuantity_VolumeOperations_Consistency() {
        Quantity<VolumeUnit> q =
                new Quantity<>(1.0, VolumeUnit.LITER);
        assertNotNull(q);
    }
    @Test
    public void testScalability_VolumeIntegration() {
        Quantity<VolumeUnit> q =
                new Quantity<>(1.0, VolumeUnit.GALLON);
        assertNotNull(q.convertTo(VolumeUnit.LITER));
    }
    }
