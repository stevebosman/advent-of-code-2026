package uk.co.stevebosman.aoc26.day05;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day05 {
  final List<FancyMicrowaveButton> buttons;
  final List<FancyMicrowaveButton> startingButtons;

  public Day05(final String buttonsText) {
    this.buttons = Arrays.stream(buttonsText.split(" "))
                         .map(FancyMicrowaveButtonFactory::toButton)
                         .toList();
    this.startingButtons = buttons.stream()
                                  .filter(b -> b instanceof FancyMicrowaveDigitButton)
                                  .toList();
  }

  private static long checkUniqueResult(final Set<Long> values, final long buttonResult) {
    if (!values.contains(buttonResult)) {
      values.add(buttonResult);
      return buttonResult;
    }
    return 0;
  }

  public long totalResults() {
    final Set<Long> values = new HashSet<>();
    long result = 0;
    for (final FancyMicrowaveButton button1 : buttons) {
      final long button1Result = button1.press(0);
      result += checkUniqueResult(values, button1Result);
      for (final FancyMicrowaveButton button2 : buttons) {
        final long button2Result = button2.press(button1Result);
        result += checkUniqueResult(values, button2Result);
        for (final FancyMicrowaveButton button3 : buttons) {
          final long button3Result = button3.press(button2Result);
          result += checkUniqueResult(values, button3Result);
        }
      }
    }
    return result;
  }
}
