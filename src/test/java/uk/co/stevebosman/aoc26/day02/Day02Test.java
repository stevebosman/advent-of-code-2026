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
            () -> Files.readString(Path.of("src", "test", "resources", "2026", "day02", "Day02Input01.txt")));

    final long actual = instance.distanceTravelled(instructions);

    assertEquals(3697L, actual);
  }

  @ParameterizedTest
  @CsvSource({
          "rybryb, 32",
          "vrvbvg, 33",
          "vvvvvv, 35",
          "groovyyoyo, 55",
          "roygbvroygbvroygbv, 103",
  })
  void givenExampleValuesCanFindLongestDistance(final String instructions, final long expected) {
    final long actual = instance.longestDistance(instructions);

    assertEquals(expected, actual);
  }

  @Test
  void givenInput01ValuesCanFindLongestDistance() {
    final String instructions = assertDoesNotThrow(
            () -> Files.readString(Path.of("src", "test", "resources", "2026/day02/Day02Input01.txt")));

    final long actual = instance.longestDistance(instructions);

    assertEquals(6109L, actual);
  }
}