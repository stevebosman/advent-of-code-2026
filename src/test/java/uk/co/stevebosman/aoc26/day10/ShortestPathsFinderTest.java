package uk.co.stevebosman.aoc26.day10;

import org.junit.jupiter.api.Test;
import uk.co.stevebosman.aoc26.util.CharacterGrid;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShortestPathsFinderTest {

  @Test
  void shortestPathLengths() {
    final List<String> raw = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day10", "Day10Example01.txt")));
    final CharacterGrid grid = new CharacterGrid(raw);
    final List<Long> actual = new ShortestPathsFinder(grid, 'S', '@', '.').shortestPathLengths();
    assertEquals(3, actual.size(), "Wrong number of routes found");
    assertAll(
            () -> assertEquals(2, actual.stream()
                                        .filter(l -> l == 8)
                                        .count()),
            () -> assertTrue(actual.contains(12L))
    );
  }
}