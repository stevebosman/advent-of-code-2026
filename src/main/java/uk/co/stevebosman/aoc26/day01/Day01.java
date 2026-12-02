package uk.co.stevebosman.aoc26.day01;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Day01 {
  public long mostCommon(final List<Long> entries) {
    final Map<Long, Long> counts = entries.stream()
                                          .collect(groupingBy(v -> v, counting()));
    return counts.entrySet()
                 .stream()
                 .sorted((o1, o2) -> -Long.compare(o1.getValue(), o2.getValue()))
                 .limit(3)
                 .map(Map.Entry::getKey)
                 .reduce(1L, (a, v) -> a * v);
  }

  public long leastCommon(final List<Long> entries) {
    final Map<Long, Long> counts = entries.stream()
                                          .collect(groupingBy(v -> v, counting()));
    return counts.entrySet()
                 .stream()
                 .sorted(Comparator.comparingLong(Map.Entry::getValue))
                 .limit(3)
                 .map(Map.Entry::getKey)
                 .reduce(1L, (a, v) -> a * v);
  }
}
