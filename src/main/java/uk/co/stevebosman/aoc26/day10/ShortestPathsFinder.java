package uk.co.stevebosman.aoc26.day10;

import uk.co.stevebosman.aoc26.util.CharacterGrid;
import uk.co.stevebosman.aoc26.util.Coordinate;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public record ShortestPathsFinder(CharacterGrid grid, char from, char to, char potential) {
  List<Long> shortestPathLengths() {
    final List<Long> lengths = new ArrayList<>();
    final List<Coordinate> coordinates = grid.findCoordinatesOf(from);
    for (final Coordinate coordinate : coordinates) {
      lengths.add(shortestPathLength(coordinate));
    }
    return lengths;
  }

  private long shortestPathLength(final Coordinate coordinate) {
    final Map<Coordinate, Long> distances = new HashMap<>();
    distances.put(coordinate, 0L);
    final Deque<Coordinate> toDo = new ArrayDeque<>();
    toDo.add(coordinate);
    while (!toDo.isEmpty()) {
      final Coordinate trying = toDo.pop();
      final long current = distances.get(trying);
      final List<Coordinate> neighbours = trying.neighbours();
      for (final Coordinate neighbour : neighbours) {
        if (checkNext(neighbour, distances, toDo, current)) {
          return current + 1;
        }
      }
    }
    return 0L;
  }

  private boolean checkNext(final Coordinate next, final Map<Coordinate, Long> distances, final Deque<Coordinate> toDo, final long current) {
    final Optional<Character> nextCharacter = grid.getAt(next);
    if (nextCharacter.isPresent()) {
      final char nextC = nextCharacter.get();
      if (nextC == to) return true;
      if (nextC == potential) {
        if (!distances.containsKey(next)) {
          toDo.add(next);
          distances.put(next, current + 1);
        }
      }
    }
    return false;
  }
}
