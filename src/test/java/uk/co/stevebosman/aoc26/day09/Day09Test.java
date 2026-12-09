package uk.co.stevebosman.aoc26.day09;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

class Day09Test {
  @ParameterizedTest
  @CsvSource({
          "Day09Example01",
          "Day09Example02",
          "Day09Example03",
  })
  void deduceShapes(final String filename) {
    final List<String> raw = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day09", filename + ".txt")));
    final Day09 instance = new Day09(raw);
    instance.deduceShapes();
    final List<String> actual = instance.toStringList();

    final List<String> expected = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day09", filename + "_Deduced.txt")));

    assertIterableEquals(expected, actual);
  }

  @ParameterizedTest
  @CsvSource({
          "Day09Example01_Deduced.txt, 290521",
          "Day09Example02_Deduced.txt, 50104",
          "Day09Example03_Deduced.txt, 1853455",
  })
  void cost(final String filename, final long expected) {
    final List<String> deduced = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day09", filename)));
    final Day09 instance = new Day09(deduced);
    final long actual = instance.printTime();

    assertEquals(expected, actual);
  }

  @Test
  void solutionPart1() {
    final List<String> raw = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day09", "Day09Input01.txt")));
    final Day09 instance = new Day09(raw);
    instance.deduceShapes();
    final long actual = instance.printTime();
    System.out.println("actual = " + actual);
  }
}