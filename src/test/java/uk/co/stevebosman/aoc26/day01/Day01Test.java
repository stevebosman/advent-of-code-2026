package uk.co.stevebosman.aoc26.day01;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Day01Test {
  final Day01 instance = new Day01();

  @Test
  void givenExample01ValuesCanFindMostCommon() {
    final List<String> rawEntries = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day01", "Day01Example01.txt")));
    final List<Long> entries = rawEntries.stream()
                                         .map(Long::parseLong)
                                         .toList();

    final long actual = instance.mostCommon(entries);

    assertEquals(186276L, actual);
  }

  @Test
  void givenInput01ValuesCanFindMostCommon() {
    final List<String> rawEntries = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day01", "Day01Input01.txt")));
    final List<Long> entries = rawEntries.stream()
                                         .map(Long::parseLong)
                                         .toList();

    final long actual = instance.mostCommon(entries);

    assertEquals(26547168L, actual);
  }

  @Test
  void givenExample01ValuesCanFindLeastCommon() {
    final List<String> rawEntries = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day01", "Day01Example01.txt")));
    final List<Long> entries = rawEntries.stream()
                                         .map(Long::parseLong)
                                         .toList();

    final long actual = instance.leastCommon(entries);

    assertEquals(193050L, actual);
  }

  @Test
  void givenInput01ValuesCanFindLeastCommon() {
    final List<String> rawEntries = assertDoesNotThrow(
            () -> Files.readAllLines(Path.of("src", "test", "resources", "2026", "day01", "Day01Input01.txt")));
    final List<Long> entries = rawEntries.stream()
                                         .map(Long::parseLong)
                                         .toList();

    final long actual = instance.leastCommon(entries);

    assertEquals(44242704L, actual);
  }
}