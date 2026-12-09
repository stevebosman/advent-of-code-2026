package uk.co.stevebosman.aoc26.day08;

public class Day08 {
  public String generatePassword(final String seed, final int passwordStart, final int passwordLength) {
    final StringBuilder sb = new StringBuilder(seed);
    final int minLength = passwordStart + passwordLength;
    int n = 1;
    while (sb.length() < minLength) {
      final String next = sb.substring(n - 1, 2 * n - 1);
      for (int i = next.length() - 1; i >= 0; i--) {
        sb.append(next.charAt(i));
      }
      n++;
    }
    return sb.substring(passwordStart - 1, passwordStart - 1 + passwordLength);
  }
}
