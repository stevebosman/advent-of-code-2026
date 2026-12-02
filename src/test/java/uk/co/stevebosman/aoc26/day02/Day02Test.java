package uk.co.stevebosman.aoc26.day02;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Day02Test {
  final Day02 instance = new Day02();

  @ParameterizedTest
  @CsvSource({
          "roygbv, 11",
          "vbgyor, 30",
          "vvvvvv, 35"
  })
  void givenExampleValuesCanFindDistanceTravelled(final String instructions, final long expected) {
    final long actual = instance.distanceTravelled(instructions);

    assertEquals(expected, actual);
  }

  @Test
  void givenInput01ValuesCanFindDistanceTravelled() {
    final String instructions = assertDoesNotThrow(
            () -> Files.readString(Path.of("src", "test", "resources", "Day02Input01.txt")));

    final long actual = instance.distanceTravelled(instructions);

    assertEquals(0L, actual);
  }
}