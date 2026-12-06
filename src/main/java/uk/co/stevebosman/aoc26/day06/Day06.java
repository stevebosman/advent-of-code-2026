package uk.co.stevebosman.aoc26.day06;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Day06 {
  /**
   * Edges held in a map of vertices to other vertices.
   * It is expected that a vertex map a->b is also held as b->a.
   */
  private final Map<Integer, Set<Integer>> edgeMap;
  private final Set<Integer> corners;

  public Day06(final List<String> vertices) {
    final Map<Integer, Set<Integer>> edgeMap = new HashMap<>();
    for (final String vertexConnections : vertices) {
      final String[] split1 = vertexConnections.split("-");
      final int from = Integer.parseInt(split1[0]);
      final Set<Integer> to = Arrays.stream(split1[1].split(","))
                                    .map(Integer::parseInt)
                                    .collect(Collectors.toSet());
      edgeMap.putIfAbsent(from, new HashSet<>());
      for (final Integer i : to) {
        edgeMap.get(from)
               .add(i);
        edgeMap.putIfAbsent(i, new HashSet<>());
        edgeMap.get(i)
               .add(from);
      }
    }
    System.out.println("=".repeat(20));
    this.edgeMap = edgeMap;

    this.corners = edgeMap.entrySet()
                          .stream()
                          .filter(e -> e.getValue()
                                        .size() == 2)
                          .map(Map.Entry::getKey)
                          .collect(Collectors.toSet());
  }

  public Map<Integer, Integer> distanceFromCorners() {
    final Map<Integer, Integer> distanceFromCorners = new HashMap<>();
    for (final Integer vertex : this.corners) {
      distanceFromCorners.put(vertex, 0);
    }
    final Deque<Integer> processing = new ArrayDeque<>(this.corners);
    while (!processing.isEmpty()) {
      final Integer v = processing.pop();
      final Integer d = distanceFromCorners.get(v);
      for (final Integer v2 : edgeMap.get(v)) {
        if (!distanceFromCorners.containsKey(v2)) {
          distanceFromCorners.put(v2, d + 1);
          processing.add(v2);
        }
      }
    }
    return distanceFromCorners;
  }

  public int centreVertex() {
    return distanceFromCorners().entrySet()
                                .stream()
                                .max(
                                        Comparator.comparingInt(
                                                Map.Entry::getValue))
                                .orElseThrow()
                                .getKey();
  }
}
