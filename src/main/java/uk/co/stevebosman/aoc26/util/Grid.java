package uk.co.stevebosman.aoc26.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class Grid<E> {
  private final int rowCount;
  private final int columnCount;
  private final List<List<E>> grid;

  public Grid(final List<String> rows, final Function<Character, E> converter) {
    this.rowCount = rows.size();
    this.columnCount = rows.getFirst()
                           .length();
    this.grid = new ArrayList<>(rowCount);
    for (int y = 0; y < rowCount; y++) {
      final String row = rows.get(y);
      final List<E> gridRow = new ArrayList<>();
      for (int x = 0; x < columnCount; x++) {
        gridRow.add(converter.apply(row.charAt(x)));
      }
      grid.add(gridRow);
    }
  }

  public int getRowCount() {
    return rowCount;
  }

  public int getColumnCount() {
    return columnCount;
  }

  public Optional<E> getAt(final int x, final int y) {
    if (x < 0 || y < 0 || x >= columnCount || y >= rowCount) {
      return Optional.empty();
    } else {
      return Optional.of(grid.get(y)
                             .get(x));
    }
  }

  public E getAt(final int x, final int y, final E defaultValue) {
    if (x < 0 || y < 0 || x >= columnCount || y >= rowCount) {
      return defaultValue;
    } else {
      return grid.get(y)
                 .get(x);
    }
  }

  public void setAt(final int x, final int y, final E newValue) {
    if (x < 0 || y < 0 || x >= columnCount || y >= rowCount) {
      throw new IndexOutOfBoundsException(
              "(%d, %d) not in (0->%d, 0->%d)".formatted(x, y, this.columnCount - 1, this.rowCount - 1));
    } else {
      grid.get(y)
          .set(x, newValue);
    }
  }
}
