package uk.co.stevebosman.aoc26.day02;

public enum Waypoint {
  red('r'),
  orange('o'),
  yellow('y'),
  green('g'),
  blue('b'),
  violet('v');

  private final char code;

  Waypoint(final char code) {
    this.code = code;
  }

  public static Waypoint toWaypoint(final char code) {
    for (final Waypoint w : values()) {
      if (code == w.code) {
        return w;
      }
    }
    throw new IllegalArgumentException("Unsupported code: " + code);
  }
}
