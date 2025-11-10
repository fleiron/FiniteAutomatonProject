package FiniteAutomatonProject;

/**
 * Детермінований скінчений автомат для виявлення підрядка {@code TEST} у вхідному рядку.
 *
 * <p>Автомат обробляє вхідний рядок посимвольно. Його стани побудовані як префікс-функція
 * для шаблону {@code TEST}, що дозволяє коректно реагувати на перекриття символів
 * (наприклад, у рядку {@code "TTEST"}).</p>
 */
public final class FiniteAutomaton {

    private static final String PATTERN = "TEST";
    private static final int[] FAILURE = {0, 0, 0, 1};

    /**
     * Множина станів автомата.
     */
    public enum State {
        /**
         * Початковий стан (S).
         */
        S,
        /**
         * Стан після прочитання префікса "T".
         */
        ONE,
        /**
         * Стан після прочитання префікса "TE".
         */
        TWO,
        /**
         * Стан після прочитання префікса "TES".
         */
        THREE,
        /**
         * Приймаючий стан (F), залишається сталим після досягнення.
         */
        F
    }

    /**
     * Обробляє вхідний рядок і повертає кінцевий стан автомата.
     *
     * @param input рядок для перевірки, допускає {@code null} як порожній рядок
     * @return кінцевий стан після обробки всіх символів
     */
    public State process(String input) {
        State currentState = State.S;
        if (input == null || input.isEmpty()) {
            return currentState;
        }

        for (char rawSymbol : input.toCharArray()) {
            char symbol = Character.toUpperCase(rawSymbol);
            currentState = nextState(currentState, symbol);
            if (currentState == State.F) {
                // Автомат залишається в стані F на будь-яких подальших символах,
                // але можна відразу завершити цикл для оптимізації.
                return State.F;
            }
        }

        return currentState;
    }

    /**
     * @param input рядок для перевірки
     * @return {@code true}, якщо автомат знаходить підрядок {@code TEST}
     */
    public boolean recognizes(String input) {
        return process(input) == State.F;
    }

    private State nextState(State state, char symbol) {
        if (state == State.F) {
            return State.F;
        }

        int prefixLength = stateToPrefixLength(state);
        prefixLength = advance(prefixLength, symbol);

        if (prefixLength == PATTERN.length()) {
            return State.F;
        }
        return prefixLengthToState(prefixLength);
    }

    private int advance(int prefixLength, char symbol) {
        while (prefixLength > 0 && PATTERN.charAt(prefixLength) != symbol) {
            prefixLength = FAILURE[prefixLength - 1];
        }
        if (PATTERN.charAt(prefixLength) == symbol) {
            prefixLength++;
        }
        return prefixLength;
    }

    private int stateToPrefixLength(State state) {
        return switch (state) {
            case S -> 0;
            case ONE -> 1;
            case TWO -> 2;
            case THREE -> 3;
            case F -> PATTERN.length();
        };
    }

    private State prefixLengthToState(int prefixLength) {
        return switch (prefixLength) {
            case 0 -> State.S;
            case 1 -> State.ONE;
            case 2 -> State.TWO;
            case 3 -> State.THREE;
            default -> throw new IllegalStateException("Unexpected prefix length: " + prefixLength);
        };
    }
}

