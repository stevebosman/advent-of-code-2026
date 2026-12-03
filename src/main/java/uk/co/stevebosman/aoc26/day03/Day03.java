package uk.co.stevebosman.aoc26.day03;

import java.util.List;

public class Day03 {
  public long countSquares(final List<String> grid) {
    final int height = grid.size();
    final int width = grid.getFirst()
                          .length();
    long total = 0L;
    for (int rowIndex = 0; rowIndex < height - 1; rowIndex++) {
      final String row = grid.get(rowIndex);
      for (int columnIndex = 0; columnIndex < width - 1; columnIndex++) {
        if (row.charAt(columnIndex) != '#') continue;
        // found a potential top left - seek potential top rights
        for (int columnIndex2 = columnIndex + 1; columnIndex2 < width; columnIndex2++) {
          if (row.charAt(columnIndex2) != '#') continue;
          // found a potential top right
          final int potentialWidth = columnIndex2 - columnIndex;
          final int potentialBottomRowIndex = rowIndex + potentialWidth;
          if (potentialBottomRowIndex >= height) continue;
          final String potentialRow = grid.get(potentialBottomRowIndex);
          if (potentialRow.charAt(columnIndex) == '#' && potentialRow.charAt(columnIndex2) == '#') {
            total++;
          }
        }
      }
    }
    return total;
  }
}
