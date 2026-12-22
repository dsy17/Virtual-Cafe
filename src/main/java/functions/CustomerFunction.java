package functions;

public class CustomerFunction {

    // processes customer's order, outputs a String[] used to pass to BaristaFunction.waitOrder
    // e.g. "order 2 coffees and 1 tea" -> {"coffee 2", "tea 1"}
    public String[] processOrder(String order) throws InvalidOrderException {
        // split on any run of spaces and/or commas, so "2 coffees,  1 tea" still works
        String[] tokens = order.trim().split("[\\s,]+");

        int coffeeCount = 0;
        int teaCount = 0;
        for (int i = 0; i < tokens.length; i++) {
            String word = tokens[i];
            if (word.equals("coffee") || word.equals("coffees")) {
                coffeeCount += quantityBefore(tokens, i);
            } else if (word.equals("tea") || word.equals("teas")) {
                teaCount += quantityBefore(tokens, i);
            }
        }

        if (coffeeCount == 0 && teaCount == 0) {
            throw new InvalidOrderException("Sorry, we only serve tea and coffee, e.g. 'order 2 coffees and 1 tea'");
        }

        return new String[] {"coffee " + coffeeCount, "tea " + teaCount};
    }

    // reads the number in front of a drink, e.g. the "2" in "2 coffees"
    private int quantityBefore(String[] tokens, int drinkIndex) throws InvalidOrderException {
        String drink = tokens[drinkIndex];
        if (drinkIndex == 0) {
            throw new InvalidOrderException("Please put a number before '" + drink + "', e.g. 'order 2 " + drink + "'");
        }

        int quantity;
        try {
            quantity = Integer.parseInt(tokens[drinkIndex - 1]);
        } catch (NumberFormatException e) {
            throw new InvalidOrderException("Please put a number before '" + drink + "', e.g. 'order 2 " + drink + "'");
        }

        if (quantity < 1) {
            throw new InvalidOrderException("You need to order at least 1 " + drink);
        }
        return quantity;
    }
}
