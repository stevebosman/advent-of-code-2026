package uk.co.stevebosman.aoc26.day05;

import java.util.*;

public class Day05 {
  final List<FancyMicrowaveButton> buttons;
  public Day05(final String buttonsText) {
    this.buttons = Arrays.stream(buttonsText.split(" ")).map(FancyMicrowaveButtonFactory::toButton).toList();
  }

  public long totalResults() {
    return 0;
  }
}
