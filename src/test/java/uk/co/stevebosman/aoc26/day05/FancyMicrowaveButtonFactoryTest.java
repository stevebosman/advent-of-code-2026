package uk.co.stevebosman.aoc26.day05;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FancyMicrowaveButtonFactoryTest {
  @ParameterizedTest
  @CsvSource({
          "[3],0,3",
          "[1],2,21",
          "[*11],123,1353",
          "[/7],118,16",
          "[/7],16,2",
          "[1->8],101,808",
          "[oct],123,173",
          "[oct],173,255",
          "[bksp],26,2",
          "[bksp],2,0",
  })
  void toButton(final String buttonText, final long startValue, final long expected) {
    assertEquals(expected, FancyMicrowaveButtonFactory.toButton(buttonText)
                                                      .press(startValue));
  }
}