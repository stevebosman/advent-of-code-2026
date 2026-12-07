package uk.co.stevebosman.aoc26.day03;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Day03Test {
  @ParameterizedTest
  @CsvSource({
          "Day03Example01.txt, 1",
          "Day03Example02.txt, 1",
          "Day03Example03.txt, 1",
          "Day03Example04.txt, 1",
          "Day03Example05.txt, 2",
          "Day03Example06.txt, 2",
          "Day03Example07.txt, 2",
          "Day03Example08.txt, 2",
          "Day03Example09.txt, 5",
          "Day03Example10.txt, 30",
          "Day03Input01.txt, 264",
  })
  void canCountSquares(final String filename, final long expected) {
    final List<String> grid = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day03", filename)));
    final long actual = new Day03(grid).countSquares();
    assertEquals(expected, actual);
  }

  @ParameterizedTest
  @CsvSource({
          "Day03Example11.txt, 1",
          "Day03Example12.txt, 1",
          "Day03Example13.txt, 1",
          "Day03Example14.txt, 1",
          "Day03Example15.txt, 6",
          "Day03Example16.txt, 6",
          "Day03Example17.txt, 5",
          "Day03Example18.txt, 196",
          "Day03Input01.txt, 941",
  })
  void canCountRotatedSquares(final String filename, final long expected) {
    final List<String> grid = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day03", filename)));
    final long actual = new Day03(grid).countRotatedSquares();
    assertEquals(expected, actual);
  }
}