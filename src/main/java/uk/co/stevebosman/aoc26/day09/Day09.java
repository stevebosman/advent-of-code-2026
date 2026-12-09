package uk.co.stevebosman.aoc26.day09;

import uk.co.stevebosman.aoc26.util.Grid;

import java.util.ArrayList;
import java.util.List;

public class Day09 {

  private final Grid<Tile> grid;

  public Day09(final List<String> raw) {
    this.grid = new Grid<>(raw, Tile::from);
  }

  public void deduceShapes() {
    int changeCount = 0;
    do {
      changeCount = 0;
      for (int y = 0; y < grid.getRowCount(); y++) {
        for (int x = 0; x < grid.getColumnCount(); x++) {
          final Tile thisTile = grid.getAt(x, y, Tile.OBSTRUCTION);
          if (thisTile == Tile.DAMAGED) {
            final Tile above = grid.getAt(x, y - 1, Tile.OBSTRUCTION);
            final Tile below = grid.getAt(x, y + 1, Tile.OBSTRUCTION);
            final Tile left = grid.getAt(x - 1, y, Tile.OBSTRUCTION);
            final Tile right = grid.getAt(x + 1, y, Tile.OBSTRUCTION);
            // detect potentials
            final List<Tile> potentials = Tile.getPotentials(above, below, left, right);

            if (potentials.size() == 1) {
              changeCount++;
              grid.setAt(x, y, potentials.getFirst());
            }
          }
        }
      }
    } while (changeCount > 0);
  }


  public List<String> toStringList() {
    final List<String> result = new ArrayList<>(grid.getRowCount());
    for (int y = 0; y < grid.getRowCount(); y++) {
      final char[] chars = new char[grid.getColumnCount()];
      for (int x = 0; x < grid.getColumnCount(); x++) {
        chars[x] = grid.getAt(x, y, Tile.OBSTRUCTION)
                       .getSymbol();
      }
      result.add(new String(chars));
    }
    return result;
  }

  public long printTime() {
    long result = 0;
    for (int y = 0; y < grid.getRowCount(); y++) {
      for (int x = 0; x < grid.getColumnCount(); x++) {
        final Tile t = grid.getAt(x, y, Tile.OBSTRUCTION);
        final long printTime = t.getBasePrintTime() * positionFactor(x, y);
        result += printTime;
      }
    }
    return result;
  }

  private long positionFactor(final int x, final int y) {
    return 1 + (1000L * x) + y;
  }
}
