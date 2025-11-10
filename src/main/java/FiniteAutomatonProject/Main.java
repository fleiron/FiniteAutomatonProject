package FiniteAutomatonProject;

public class Main {
    public static void main(String[] args) {
        FiniteAutomaton automaton = new FiniteAutomaton();
        String input = args.length > 0 ? args[0] : "";
        FiniteAutomaton.State finalState = automaton.process(input);
        System.out.println("Input: " + input);
        System.out.println("Final state: " + finalState);
        System.out.println("Contains TEST: " + (finalState == FiniteAutomaton.State.F));
    }
}