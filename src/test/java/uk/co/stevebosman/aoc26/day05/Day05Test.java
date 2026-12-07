package uk.co.stevebosman.aoc26.day05;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Day05Test {
  @ParameterizedTest
  @CsvSource({
          "Day05Example01.txt, 4268",
          "Day05Input01.txt, 20445",
  })
  void totalResults(final String filename, final long expected) {
    final String buttons = assertDoesNotThrow(
            () -> Files.readString(Path.of("src", "test", "resources", "2026", "day05", filename)));
    final long actual = new Day05(buttons).totalResults();
    assertEquals(expected, actual);
  }

  @ParameterizedTest
  @CsvSource({
          "Day05Example01.txt, 35332647",
          "Day05Input01.txt, 40091834",
  })
  void totalPossible(final String filename, final long expected) {
    final String buttons = assertDoesNotThrow(
            () -> Files.readString(Path.of("src", "test", "resources", "2026", "day05", filename)));
    final long actual = new Day05(buttons).totalPossible();
    assertEquals(expected, actual);
  }
}