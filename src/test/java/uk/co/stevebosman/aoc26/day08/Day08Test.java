package uk.co.stevebosman.aoc26.day08;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day08Test {
  final Day08 instance = new Day08();

  @ParameterizedTest
  @CsvSource({
          "abcde, 60, 8, dceacbed",
          "kpscdgjf, 1449, 16, sjgdckfjgdpsdcsj",
  })
  void partOne(final String seed, final int passwordStart, final int passwordLength, final String expected) {
    final String actual = instance.generatePassword(seed, passwordStart, passwordLength);
    assertEquals(expected, actual);
  }
}