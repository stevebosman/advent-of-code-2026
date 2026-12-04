package uk.co.stevebosman.aoc26.day02;

public enum Waypoint {
  red('r'),
  orange('o'),
  yellow('y'),
  green('g'),
  blue('b'),
  violet('v');

  public static final int COUNT = Waypoint.values().length;
  private final char code;
  private final String codeString;

  Waypoint(final char code) {
    this.code = code;
    this.codeString = "" + code;
  }

  public static Waypoint toWaypoint(final char code) {
    for (final Waypoint w : values()) {
      if (code == w.code) {
        return w;
      }
    }
    throw new IllegalArgumentException("Unsupported code: " + code);
  }

  public Waypoint next() {
    final int nextOrdinal = this.ordinal() + 1;
    return nextOrdinal == COUNT
           ? Waypoint.values()[0]
           : Waypoint.values()[nextOrdinal];
  }

  public char getCode() {
    return code;
  }

  public String getCodeString() {
    return codeString;
  }
}
