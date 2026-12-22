package functions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CustomerFunctionTest {

    private final CustomerFunction customer = new CustomerFunction();

    @Test
    void parsesCoffeeAndTea() throws InvalidOrderException {
        String[] result = customer.processOrder("order 2 coffees and 1 tea");
        assertArrayEquals(new String[]{"coffee 2", "tea 1"}, result);
    }

    @Test
    void parsesOnlyOneDrinkType() throws InvalidOrderException {
        String[] result = customer.processOrder("order 3 teas");
        assertArrayEquals(new String[]{"coffee 0", "tea 3"}, result);
    }

    @Test
    void addsUpTheSameDrinkMentionedTwice() throws InvalidOrderException {
        String[] result = customer.processOrder("order 1 tea and 3 tea");
        assertArrayEquals(new String[]{"coffee 0", "tea 4"}, result);
    }

    @Test
    void ignoresExtraSpacesAndCommas() throws InvalidOrderException {
        String[] result = customer.processOrder("order  2 coffees, 1 tea");
        assertArrayEquals(new String[]{"coffee 2", "tea 1"}, result);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "order coffee",       // no number
            "order a coffee",     // word instead of number
            "order 0 coffee",     // zero
            "order -2 tea",       // negative
            "order 2 biscuits",   // nothing we sell
            "order ",             // empty order
            "coffee"              // drink with nothing before it
    })
    void rejectsInvalidOrders(String order) {
        assertThrows(InvalidOrderException.class, () -> customer.processOrder(order));
    }
}
