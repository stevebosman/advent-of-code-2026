package uk.co.stevebosman.aoc26.day09;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public enum Tile {
  OBSTRUCTION('#', 0),
  DAMAGED('.', 0),
  VBAR('|', 2),
  HBAR('-', 3),
  F('F', 5),
  SEVEN('7', 7),
  L('L', 11),
  J('J', 13);

  Tile(final char symbol, final int basePrintTime) {
    this.symbol = symbol;
    this.basePrintTime = basePrintTime;
  }

  private final char symbol;
  private final int basePrintTime;

  public char getSymbol() {
    return symbol;
  }

  public int getBasePrintTime() {
    return basePrintTime;
  }

  private Set<Tile> canHaveAbove() {
    return switch (this) {
      case DAMAGED -> Set.of(VBAR,HBAR,L,J,F,SEVEN);
      case OBSTRUCTION,HBAR,F,SEVEN -> Set.of(HBAR,J,L);
      case VBAR, L, J -> Set.of(VBAR, F,SEVEN);
    };
  }

  private Set<Tile> canHaveBelow() {
    return switch (this) {
      case DAMAGED -> Set.of(VBAR,HBAR,L,J,F,SEVEN);
      case OBSTRUCTION,HBAR, L, J -> Set.of(HBAR,F,SEVEN);
      case VBAR, F, SEVEN -> Set.of(VBAR,L,J);
    };
  }

  private Set<Tile> canHaveLeft() {
    return switch (this) {
      case DAMAGED -> Set.of(VBAR,HBAR,L,J,F,SEVEN);
      case OBSTRUCTION, VBAR, L, F -> Set.of(VBAR,J,SEVEN);
      case HBAR, J, SEVEN -> Set.of(HBAR, L, F);
    };
  }

  private Set<Tile> canHaveRight() {
    return switch (this) {
      case DAMAGED -> Set.of(VBAR,HBAR,L,J,F,SEVEN);
      case OBSTRUCTION, VBAR, J, SEVEN -> Set.of(VBAR, L, F);
      case HBAR, L, F -> Set.of(HBAR, J, SEVEN);
    };
  }

  public static Tile from(final char c) {
    return Arrays.stream(values()).filter(t -> t.getSymbol() == c).findFirst().orElse(DAMAGED);
  }

  public static List<Tile> getPotentials(final Tile above, final Tile below, final Tile left, final Tile right) {
    final List<Tile> tiles = new ArrayList<>(above.canHaveBelow());
    tiles.retainAll(below.canHaveAbove());
    tiles.retainAll(left.canHaveRight());
    tiles.retainAll(right.canHaveLeft());

    return tiles;
  }
}
