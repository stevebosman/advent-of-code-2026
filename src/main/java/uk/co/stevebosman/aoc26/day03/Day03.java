package uk.co.stevebosman.aoc26.day03;

import uk.co.stevebosman.aoc26.util.Coordinate;

import java.util.List;

public class Day03 {
  public static final char TREE = '#';
  private final List<String> grid;
  private final int height;
  private final int width;

  public Day03(final List<String> grid) {
    this.grid = grid;
    this.height = grid.size();
    this.width = grid.getFirst()
                     .length();
  }

  public long countSquares() {
    long total = 0L;
    for (int rowIndex = 0; rowIndex < height - 1; rowIndex++) {
      final String row = grid.get(rowIndex);
      for (int columnIndex = 0; columnIndex < width - 1; columnIndex++) {
        if (row.charAt(columnIndex) != TREE) continue;
        // found a potential top left - seek potential top rights
        for (int columnIndex2 = columnIndex + 1; columnIndex2 < width; columnIndex2++) {
          if (row.charAt(columnIndex2) != TREE) continue;
          // found a potential top right
          final int potentialWidth = columnIndex2 - columnIndex;
          final int potentialBottomRowIndex = rowIndex + potentialWidth;
          if (potentialBottomRowIndex >= height) continue;
          final String potentialRow = grid.get(potentialBottomRowIndex);
          if (potentialRow.charAt(columnIndex) == TREE && potentialRow.charAt(columnIndex2) == TREE) {
            total++;
          }
        }
      }
    }
    return total;
  }

  public long countRotatedSquares() {
    long total = 0L;
    for (int rowIndex = 0; rowIndex < height - 1; rowIndex++) {
      final String row = grid.get(rowIndex);
      for (int columnIndex = 0; columnIndex < width - 1; columnIndex++) {
        if (row.charAt(columnIndex) != TREE) continue;
        // found a potential top left - seek potential top right
        final Coordinate potentialTopLeftVertex = new Coordinate(columnIndex, rowIndex);

        for (int rowIndex2 = rowIndex; rowIndex2 < height; rowIndex2++) {
          final String row2 = grid.get(rowIndex2);
          for (int columnIndex2 = columnIndex + 1; columnIndex2 < width; columnIndex2++) {
            if (row2.charAt(columnIndex2) == TREE) {
              // found a potential top right
              final Coordinate potentialTopRightVertex = new Coordinate(columnIndex2, rowIndex2);
              if (isRotatedSquare(potentialTopLeftVertex, potentialTopRightVertex)) {
                total++;
              }
            }
          }
        }

      }
    }
    return total;
  }

  /**
   * Determine if the two coordinates are vertices of a rotated square.
   *
   * @param potentialTopLeftVertex  other potential vertex.
   * @param potentialTopRightVertex potential vertex.
   * @return true if the given vertices are part of a rotated square.
   */
  private boolean isRotatedSquare(final Coordinate potentialTopLeftVertex, final Coordinate potentialTopRightVertex) {
    final int distanceX = potentialTopRightVertex.x() - potentialTopLeftVertex.x();
    final int distanceY = potentialTopRightVertex.y() - potentialTopLeftVertex.y();

    final Coordinate potentialBottomLeftVertex = new Coordinate(potentialTopLeftVertex.x() - distanceY,
                                                                potentialTopLeftVertex.y() + distanceX);
    final Coordinate potentialBottomRightVertex = new Coordinate(potentialTopRightVertex.x() - distanceY,
                                                                 potentialTopRightVertex.y() + distanceX);

    return isTree(grid, potentialBottomLeftVertex) && isTree(grid, potentialBottomRightVertex);
  }

  private boolean isTree(final List<String> grid, final Coordinate potential) {
    boolean result = false;
    if (potential.y() >= 0 && potential.y() < height) {
      if (potential.x() >= 0 && potential.x() < width) {
        if (grid.get(potential.y())
                .charAt(potential.x()) == TREE) {
          result = true;
        }
      }
    }
    return result;
  }
}
