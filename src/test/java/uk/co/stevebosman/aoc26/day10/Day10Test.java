package uk.co.stevebosman.aoc26.day10;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Day10Test {

  @ParameterizedTest
  @CsvSource({
          "Day10Example01.txt, 28",
          "Day10Example02.txt, 48384",
          "Day10Input01.txt, 32286965760",
  })
  void regionsProduct(final String filename, final long expected) {
    final List<String> raw = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day10", filename)));
    final Day10 instance = new Day10(raw);
    assertEquals(expected, instance.regionsProduct());
  }
}