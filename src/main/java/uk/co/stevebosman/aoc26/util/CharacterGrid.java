package uk.co.stevebosman.aoc26.util;

import java.util.List;
import java.util.Optional;

public class CharacterGrid {
  private final int rowCount;
  private final int columnCount;
  private final char[][] grid;

  public CharacterGrid(final List<String> rows) {
    this.rowCount = rows.size();
    this.columnCount = rows.getFirst()
                           .length();
    this.grid = new char[rowCount][columnCount];
    for (int y = 0; y < rowCount; y++) {
      grid[y] = rows.get(y)
                    .toCharArray();
    }
  }

  public int getRowCount() {
    return rowCount;
  }

  public int getColumnCount() {
    return columnCount;
  }

  public Optional<Character> getAt(final int x, final int y) {
    if (x < 0 || y < 0 || x >= columnCount || y >= rowCount) {
      return Optional.empty();
    } else {
      return Optional.of(grid[y][x]);
    }
  }

  public char getAt(final int x, final int y, final char defaultValue) {
    if (x < 0 || y < 0 || x >= columnCount || y >= rowCount) {
      return defaultValue;
    } else {
      return grid[y][x];
    }
  }

  public void setAt(final int x, final int y, final char newValue) {
    if (x < 0 || y < 0 || x >= columnCount || y >= rowCount) {
      throw new IndexOutOfBoundsException(
              "(%d, %d) not in (0->%d, 0->%d)".formatted(x, y, this.columnCount - 1, this.rowCount - 1));
    } else {
      grid[y][x] = newValue;
    }
  }
}
