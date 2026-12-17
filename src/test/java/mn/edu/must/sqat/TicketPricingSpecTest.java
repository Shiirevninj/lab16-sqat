package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Спецификацид үндэслэсэн EP болон BVA тестүүд.
 */
class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 0",
        "4, 0",
        "5, 0",
        "6, 5000",
        "7, 5000",
        "16, 5000",
        "17, 5000",
        "18, 10000",
        "19, 10000",
        "63, 10000",
        "64, 10000",
        "65, 4000",
        "66, 4000",
        "119, 4000",
        "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @ParameterizedTest
    @ValueSource(ints = {-2, -1, 121, 122})
    void invalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class,
                () -> tp.basePrice(age));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void invalidGroupSizeThrows(int groupSize) {
        assertThrows(IllegalArgumentException.class,
                () -> tp.finalPrice(18, false, groupSize));
    }

    @ParameterizedTest
    @CsvSource({
        "18, false, 1, 10000",
        "18, false, 2, 10000",
        "18, false, 8, 10000",
        "18, false, 9, 10000",
        "18, false, 10, 8500",
        "18, false, 11, 8500",
        "18, true, 1, 12000",
        "18, true, 9, 12000",
        "18, true, 10, 10200",
        "18, true, 11, 10200",
        "5, true, 10, 0",
        "6, true, 10, 5100",
        "65, true, 10, 4080"
    })
    void finalPriceAtBoundaries(int age, boolean weekend,
            int groupSize, int expected) {
        assertEquals(expected,
                tp.finalPrice(age, weekend, groupSize));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 121})
    void finalPriceInvalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class,
                () -> tp.finalPrice(age, false, 1));
    }
}
