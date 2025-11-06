package it.lorisugolini;

import java.util.Map;
import java.util.Stack;

public class MainClass implements Function<String, Boolean> {

    private final Map<Character, Character> MATCHING_PARENTHESIS = Map.of('(', ')', '[', ']', '{', '}');

    public Boolean execute(String input) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < input.length(); i++) {
            Character c = input.charAt(i);
            if (isAnOpenParenthesis(c)) {
                stack.push(c);
            } else if (isACloseParenthesis(c)) {
                Character lastOpenedParenthesis = stack.pop();
                if (!matchParenthesis(lastOpenedParenthesis, c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    private boolean isAnOpenParenthesis(Character c) {
        return MATCHING_PARENTHESIS.containsKey(c);
    }

    private boolean isACloseParenthesis(Character c) {
        return MATCHING_PARENTHESIS.containsValue(c);
    }

    private boolean matchParenthesis(Character opened, Character closed) {
        return MATCHING_PARENTHESIS.get(opened) == closed;
    }

}