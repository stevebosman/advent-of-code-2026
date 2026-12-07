package uk.co.stevebosman.aoc26.day06;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Day06Test {
  @ParameterizedTest
  @CsvSource({
//          "Day06Example01.txt, 6",
          "Day06Input01.txt, 1655",
  })
  void totalResults(final String filename, final long expected) {
    final List<String> vertices = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day06", filename)));
    final Day06 instance = new Day06(vertices);
    assertEquals(expected, instance.centreVertex());
    final int pad = (int) Math.log10(instance.size()) + 1;
    System.out.println("grid:\n" + Arrays.stream(instance.toGrid())
                                         .map(
                                                 l -> Arrays.stream(l)
                                                            .mapToObj(v -> String.format("%" + pad + "s", v))
                                                            .collect(Collectors.joining(", ", "[", "]"))
                                         )
                                         .collect(Collectors.joining("\n")));
  }

}