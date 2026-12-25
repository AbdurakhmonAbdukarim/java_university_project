package com.epam.bsp.entity;

import static com.epam.bsp.TestAssertions.assertEquals;
import static com.epam.bsp.TestAssertions.assertThrows;
import static com.epam.bsp.TestAssertions.assertTrue;

/**
 * Unit tests for {@link Furniture}, {@link Chair}, {@link Table}, and {@link Sofa}.
 */
public class EntityTest {
    public static void runAll() {
        testValidEntitiesAndTotalCost();
        testInvalidArguments();
    }

    private static void testValidEntitiesAndTotalCost() {
        Chair chair = new Chair(1, "Ergonomic Mesh", 149.50, 12.5, 4, "Mesh", true, 130);
        assertEquals("Chair", chair.getCategory(), "Chair category mismatch");
        assertEquals(598.00, chair.getTotalCost(), "Chair total cost mismatch");
        assertTrue(chair.toString().contains("Total: $598.00"), "toString should display total cost");

        Table table = new Table(2, "Oak Dining", 450.00, 38.0, 2, "Rectangular", 6, 180, 90, 75);
        assertEquals("Table", table.getCategory(), "Table category mismatch");
        assertEquals(6, table.getSeatingCapacity(), "Table seating mismatch");

        Sofa sofa = new Sofa(3, "Nordic Velvet", 890.00, 62.0, 3, "Velvet", 3, true);
        assertEquals("Sofa", sofa.getCategory(), "Sofa category mismatch");
        assertTrue(sofa.isFoldable(), "Sofa foldable flag mismatch");
    }

    private static void testInvalidArguments() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Chair(0, "Bad", 100.0, 5.0, 1, "Wood", false, 100),
                "Non-positive id should fail");
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(1, " ", 100.0, 10.0, 1, "Round", 4, 100, 100, 75),
                "Blank name should fail");
        assertThrows(
                IllegalArgumentException.class,
                () -> new Sofa(1, "BadSofa", -50.0, 40.0, 1, "Leather", 3, false),
                "Negative price should fail");
    }
}
