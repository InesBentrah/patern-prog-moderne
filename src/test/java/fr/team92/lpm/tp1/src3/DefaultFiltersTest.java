package fr.team92.lpm.tp1.src3;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DefaultFiltersTest {

    @Test
    @Order(1)
    public void testAlwaysTrue() {
        System.out.println("\n▶ Test du filtre ALWAYS_TRUE");
        assertTrue(DefaultFilters.ALWAYS_TRUE.test("any message"));
        assertTrue(DefaultFilters.ALWAYS_TRUE.test(null));
    }

    @Test
    @Order(2)
    public void testAlwaysFalse() {
        System.out.println("\n▶ Test du filtre ALWAYS_FALSE");
        assertFalse(DefaultFilters.ALWAYS_FALSE.test("any message"));
        assertFalse(DefaultFilters.ALWAYS_FALSE.test(null));
    }

    @Test
    @Order(3)
    public void testNotNull() {
        System.out.println("\n▶ Test du filtre NOT_NULL");
        assertTrue(DefaultFilters.NOT_NULL.test("any message"));
        assertFalse(DefaultFilters.NOT_NULL.test(null));
    }

    @Test
    @Order(4)
    public void testStringEmpty() {
        System.out.println("\n▶ Test du filtre STRING_EMPTY");
        assertTrue(DefaultFilters.STRING_EMPTY.test(""));
        assertFalse(DefaultFilters.STRING_EMPTY.test("not empty"));
        assertFalse(DefaultFilters.STRING_EMPTY.test(new Object()));
        assertFalse(DefaultFilters.STRING_EMPTY.test(null));
    }
}