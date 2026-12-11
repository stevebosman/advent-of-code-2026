package uk.co.stevebosman.aoc26.day10;

import uk.co.stevebosman.aoc26.util.CharacterGrid;

import java.util.ArrayList;
import java.util.List;

public class Day10 {
  final List<CharacterGrid> grids;

  public Day10(final List<String> raw) {
    this.grids = new ArrayList<>();
    final List<String> working = new ArrayList<>();
    for (final String line : raw) {
      if (line.isBlank()) {
        grids.add(new CharacterGrid(working));
        working.clear();
      } else {
        working.add(line);
      }
    }
    grids.add(new CharacterGrid(working));
  }

  public long regionsProduct() {
    return grids.stream()
                .map(g -> new ShortestPathsFinder(g, '@', 'S', '.').shortestPathLengths()
                                                                   .stream()
                                                                   .reduce(Long::sum)
                                                                   .orElse(0L))
                .reduce(1L, (a, v) -> a * v);
  }
}
