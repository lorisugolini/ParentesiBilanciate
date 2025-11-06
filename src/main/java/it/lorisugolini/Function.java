package it.lorisugolini;

@FunctionalInterface
public interface Function<IN, OUT> {
    OUT execute(IN input);
}
