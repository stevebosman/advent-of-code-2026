package uk.co.stevebosman.aoc26.day07;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import uk.co.stevebosman.aoc26.day05.Day05;
import uk.co.stevebosman.aoc26.day06.Day06;
import uk.co.stevebosman.aoc26.util.Coordinate;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Day07Test {
  @ParameterizedTest
  @CsvSource({
          "Day07Example01.txt, 10185, 13797",
          "Day07Input01.txt, 19621, 15815",
  })
  void totalResults(final String filename, final int expectedX, final int expectedY) {
    final List<String> locations = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day07", filename)));
    final Coordinate actual = new Day07(locations).shovelLocation();
    assertEquals(new Coordinate(expectedX, expectedY), actual);
  }

}