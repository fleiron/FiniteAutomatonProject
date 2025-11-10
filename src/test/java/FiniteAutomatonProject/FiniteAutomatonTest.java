package FiniteAutomatonProject;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class FiniteAutomatonTest {

    private final FiniteAutomaton automaton = new FiniteAutomaton();

    @ParameterizedTest(name = "[{index}] \"{0}\" -> {1}")
    @MethodSource("finalStateProvider")
    void shouldReturnExpectedFinalState(String input, FiniteAutomaton.State expectedState) {
        assertEquals(expectedState, automaton.process(input));
    }

    @ParameterizedTest(name = "[{index}] recognizes \"{0}\"")
    @MethodSource("positiveCases")
    void shouldRecognizeTestSubstring(String input) {
        assertTrue(automaton.recognizes(input));
    }

    private static Stream<Arguments> finalStateProvider() {
        return Stream.of(
                arguments(null, FiniteAutomaton.State.S),
                arguments("", FiniteAutomaton.State.S),
                arguments("abc", FiniteAutomaton.State.S),
                arguments("tes", FiniteAutomaton.State.THREE),
                arguments("abcTES", FiniteAutomaton.State.THREE),
                arguments("abcTESTabc", FiniteAutomaton.State.F),
                arguments("TeSt", FiniteAutomaton.State.F)
        );
    }

    private static Stream<Arguments> positiveCases() {
        return Stream.of(
                arguments("TEST"),
                arguments("abcTESTabc"),
                arguments("TTEST"),         // перекриття, яке ламало початкову діаграму
                arguments("TES TEST"),      // пробіл між частинами, але містить «TEST»
                arguments("teSting"),       // регістр неважливий
                arguments("TESTTEST")       // декілька входжень
        );
    }
}

