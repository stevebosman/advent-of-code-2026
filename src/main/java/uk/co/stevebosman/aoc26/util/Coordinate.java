package uk.co.stevebosman.aoc26.util;

import java.util.List;

public record Coordinate(int x, int y) {
  public List<Coordinate> neighbours() {
    return List.of(left(), right(), above(), below());
  }

  public Coordinate left() {
    return new Coordinate(x - 1, y);
  }

  public Coordinate right() {
    return new Coordinate(x + 1, y);
  }

  public Coordinate above() {
    return new Coordinate(x, y - 1);
  }

  public Coordinate below() {
    return new Coordinate(x, y + 1);
  }
}
