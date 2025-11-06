package it.lorisugolini;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

class MainClassParameterizedTest {

    static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("(cosa [casa] prova)", true, "sono bilanciate"),
                Arguments.of("(11 [10) 9]", false, "non sono bilanciate")
                // ...
        );
    }

    @ParameterizedTest(name = "{2}")
    @MethodSource("testData")
    void excecuteOnTestData(String input, Boolean expectedResult, String message) {
        Function<String, Boolean> mainClass = new MainClass();

        Boolean actual = mainClass.execute(input);

        assertEquals(expectedResult, actual);
    }


}