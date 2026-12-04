package uk.co.stevebosman.aoc26.day04;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import uk.co.stevebosman.aoc26.day03.Day03;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Day04Test {
  final Day04 instance = new Day04();

  @ParameterizedTest
  @CsvSource({
          "rgbrgbrgbr,3",
          "?rv,2",
          "o??v???y,5",
          "??bg?v??,4",
          "??b?????,1",
          "???,1",
          "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r,16",
  })
  void minimalInstructionCount(final String corruptedBarcode, final int expected) {
    final int actual = instance.minimalInstructionCount(corruptedBarcode);
    assertEquals(expected, actual);
  }

  @ParameterizedTest
  @CsvSource({
          "Day04Example01.txt, 16",
          "Day04Input01.txt, 0",
  })
  void minimalInstructionTotal(final String filename, final long expected) {
    final List<String> corruptedBarcodes = assertDoesNotThrow(() -> Files.readAllLines(
            Path.of("src", "test", "resources", "2026", "day04", filename)));
    final long actual = instance.minimalInstructionTotal(corruptedBarcodes);
    assertEquals(expected, actual);
  }

  @ParameterizedTest
  @CsvSource({
          "Day04Example02.txt, 16",
          "Day04Input01.txt, 0",
  })
  void minimalInstructionTotalPart2(final String filename, final long expected) {
    final String corruptedBarcode = assertDoesNotThrow(() -> {
      try(final Stream<String> lines = Files.lines(
              Path.of("src", "test", "resources", "2026", "day04", filename))) {
        return lines.reduce("", (a, s) -> a + s);
      }
    });
    System.out.println("corruptedBarcode = " + corruptedBarcode);
    final long actual = instance.minimalInstructionCount(corruptedBarcode);
    assertEquals(expected, actual);
  }
}