package uk.co.stevebosman.aoc26.day05;

public class FancyMicrowaveDigitButton implements FancyMicrowaveButton {
  private final long digit;
  public FancyMicrowaveDigitButton(final long digit) {
    this.digit = digit;
  }
  @Override
  public long press(long currentValue) {
    return currentValue*10+digit;
  }
}
