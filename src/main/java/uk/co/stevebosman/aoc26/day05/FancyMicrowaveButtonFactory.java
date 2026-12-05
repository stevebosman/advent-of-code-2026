package uk.co.stevebosman.aoc26.day05;

public class FancyMicrowaveButtonFactory {
  public static final FancyMicrowaveButton OCT_FANCY_MICROWAVE_BUTTON = currentValue -> Long.parseLong(
          Long.toOctalString(currentValue));
  public static final FancyMicrowaveButton BKSP_FANCY_MICROWAVE_BUTTON = currentValue -> currentValue / 10;

  public static FancyMicrowaveButton toButton(final String fullButtonText) {
    final String buttonText = fullButtonText.substring(1, fullButtonText.length() - 1);
    if ("oct".equals(buttonText)) {
      return OCT_FANCY_MICROWAVE_BUTTON;
    } else if ("bksp".equals(buttonText)) {
      return BKSP_FANCY_MICROWAVE_BUTTON;
    } else if (buttonText.startsWith("*")) {
      return currentValue -> currentValue * Long.parseLong(buttonText.substring(1));
    } else if (buttonText.startsWith("/")) {
      return currentValue -> currentValue / Long.parseLong(buttonText.substring(1));
    } else if (buttonText.contains("->")) {
      final int arrowLoc = buttonText.indexOf("->");
      final String from = buttonText.substring(0, arrowLoc);
      final String to = buttonText.substring(arrowLoc + 2);
      return currentValue -> Long.parseLong(Long.toString(currentValue)
                                                .replaceAll(from, to));
    } else {
      return currentValue -> currentValue * 10 + Long.parseLong(buttonText);
    }
  }
}
