package uk.co.stevebosman.aoc26.day06;

import uk.co.stevebosman.aoc26.util.Coordinate;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Day06 {
  /**
   * Edges held in a map of vertices to other vertices.
   * It is expected that a vertex map a->b is also held as b->a.
   */
  private final Map<Integer, NavigableSet<Integer>> edgeMap;
  private final NavigableSet<Integer> corners;
  private final NavigableSet<Integer> sides;
  private final NavigableSet<Integer> inners;

  public Day06(final List<String> vertices) {
    final Map<Integer, NavigableSet<Integer>> edgeMap = new HashMap<>();
    for (final String vertexConnections : vertices) {
      final String[] split1 = vertexConnections.split("-");
      final int from = Integer.parseInt(split1[0]);
      final Set<Integer> to = Arrays.stream(split1[1].split(","))
                                    .map(Integer::parseInt)
                                    .collect(Collectors.toUnmodifiableSet());
      edgeMap.putIfAbsent(from, new TreeSet<>());
      for (final Integer i : to) {
        edgeMap.get(from)
               .add(i);
        edgeMap.putIfAbsent(i, new TreeSet<>());
        edgeMap.get(i)
               .add(from);
      }
    }
    System.out.println("=".repeat(20));
    this.edgeMap = edgeMap;

    this.corners = filterByConnectionCount(edgeMap, 2);
    this.sides = filterByConnectionCount(edgeMap, 3);
    this.inners = filterByConnectionCount(edgeMap, 4);
  }

  private static TreeSet<Integer> filterByConnectionCount(final Map<Integer, NavigableSet<Integer>> edgeMap, final int connectionCount) {
    return edgeMap.entrySet()
                  .stream()
                  .filter(e -> e.getValue()
                                .size() == connectionCount)
                  .map(Map.Entry::getKey)
                  .collect(Collectors.toCollection(TreeSet::new));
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

  public int[][] toGrid() {
    final int size = (int) Math.sqrt(edgeMap.size());

    final Map<Coordinate, NavigableSet<Integer>> potentials = new HashMap<>();
    for (int x = 0; x < size; x++) {
      for (int y = 0; y < size; y++) {
        potentials.put(new Coordinate(x, y), new TreeSet<>());
      }
    }

    final int[][] grid = new int[size][size];
    final Integer startCorner = corners.first();
    grid[0][0] = startCorner;
    potentials.get(new Coordinate(0, 0))
              .add(startCorner);

    final Integer startEdge = edgeMap.get(startCorner)
                                     .first();
    potentials.get(new Coordinate(1, 0))
              .add(startEdge);
    grid[1][0] = startEdge;
    potentials.get(new Coordinate(1, 1))
              .addAll(edgeMap.get(startEdge)
                             .stream()
                             .filter(inners::contains)
                             .toList());
    potentials.get(new Coordinate(2, 0))
              .addAll(edgeMap.get(startEdge)
                             .stream()
                             .filter(c ->
                                             !c.equals(startCorner) && (sides.contains(c) || corners.contains(c))
                             )
                             .toList());

    final Integer otherStartEdge = edgeMap.get(startCorner)
                                          .last();
    potentials.get(new Coordinate(0, 1))
              .add(otherStartEdge);
    grid[0][1] = otherStartEdge;
    potentials.get(new Coordinate(1, 1))
              .retainAll(edgeMap.get(otherStartEdge)
                                .stream()
                                .filter(inners::contains)
                                .toList());
    potentials.get(new Coordinate(0, 2))
              .addAll(edgeMap.get(otherStartEdge)
                             .stream()
                             .filter(c ->
                                             !c.equals(startCorner) && (sides.contains(c) || corners.contains(c))
                             )
                             .toList());
    // populate first row
    for (int y = 0; y < size; y++) {
      for (int x = 0; x < size; x++) {
        final int prevRowValue = y < 1 || x < 1
                                 ? 0
                                 : grid[y-1][x - 1];
        final int prevRowValue3 = y < 2
                                 ? 0
                                 : grid[y-2][x];
        removeIfExists(potentials, new Coordinate(x,y), prevRowValue);
        removeIfExists(potentials, new Coordinate(x,y), prevRowValue3);

        final NavigableSet<Integer> potentialNodes = potentials.get(new Coordinate(x, y));
        if (potentialNodes.size() == 1) {
          final Integer v = potentialNodes.first();
          grid[y][x] = v;
          removeIfExists(potentials, new Coordinate(x - 1, y + 1), v);
          removeIfExists(potentials, new Coordinate(x + 1, y + 1), v);
          final NavigableSet<Integer> neigbourNodes = edgeMap.get(v);

          // Find potentials below
          if (x != 0 || y != 0) {
            final int prevRowValue2 = y < 1 || x < 1
                                     ? 0
                                     : grid[y-1][x - 1];
            final List<Integer> allowed = x == size - 1 || x == 0
                                          ? neigbourNodes
                                            .stream()
                                            .filter(c -> !c.equals(prevRowValue2) && (sides.contains(c) || corners.contains(c)))
                                            .toList()
                                          : neigbourNodes
                                            .stream()
                                            .filter(inners::contains)
                                            .toList();
            final NavigableSet<Integer> downNodeSet = potentials.get(new Coordinate(x, y + 1));
            if (downNodeSet!=null) {
              if (downNodeSet.isEmpty()) {
                downNodeSet.addAll(allowed);
              } else {
                downNodeSet.retainAll(allowed);
              }
              if (downNodeSet.size() == 1) {
                grid[y + 1][x] = downNodeSet.first();
              }
            }
          }

          final NavigableSet<Integer> rightNodeSet = potentials.get(new Coordinate(x + 1, y));
          if (rightNodeSet != null) {
            final int prev = x < 1
                             ? 0
                             : grid[y][x - 1];
            final List<Integer> allowed = y == size - 1 || y == 0
                                          ? neigbourNodes
                                            .stream()
                                            .filter(c -> !c.equals(prev) && (sides.contains(c) || corners.contains(c)))
                                            .toList()
                                          : neigbourNodes
                                            .stream()
                                            .filter(inners::contains)
                                            .toList();
            if (rightNodeSet.isEmpty()) {
              rightNodeSet.addAll(allowed);
            } else {
              rightNodeSet.retainAll(allowed);
            }
            if (rightNodeSet.size() == 1) {
              grid[y][x + 1] = rightNodeSet.first();
            }
          }
        }
      }
    }

    final String[][] potentialsText = new String[size][size];
    for (int y = 0; y < size; y++) {
      for (int x = 0; x < size; x++) {
        potentialsText[y][x] = potentials.get(new Coordinate(x,y)).toString();
        if (grid[y][x]>=1 && grid[y][x]<=3 || grid[y][x]==2026) {
          System.out.println(grid[y][x] + ": (x,y) = " + x + "," + y);
        }
      }
    }


    /*
     Manual Steps:

    target:
    1:47,30
    2:29,59
    3:56,35


    1: (x,y) = 36,13
    2: (x,y) = 7,31
    3: (x,y) = 31,4
    2026: (x,y) = 9,18

    flip and negate

    1: (x,y) = -13,-36
    2: (x,y) = -31,-7
    3: (x,y) = -4,-31
    2026: (x,y) = -18,-9

    add (31,36)
    1: (x,y) = 18,0
    2: (x,y) = 0,29
    3: (x,y) = 27,5
    2026: (x,y) = 13,27

    add (29,30)
    1: (x,y) = 47,40
    2: (x,y) = 29,59
    3: (x,y) = 56,35
    2026: (x,y) = 42,57

    */

    return grid;
  }

  private static void removeIfExists(Map<Coordinate, NavigableSet<Integer>> potentials, Coordinate coord, Integer v) {
    if (potentials.containsKey(coord)) potentials.get(coord).remove(v);
  }

  public int size() {
    return edgeMap.size();
  }
}
