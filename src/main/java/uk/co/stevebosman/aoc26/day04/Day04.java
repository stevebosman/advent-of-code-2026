package uk.co.stevebosman.aoc26.day04;

import java.util.List;

public class Day04 {
  public int minimalInstructionCount(final String barcode) {
    final int length = barcode.length();
    outer:
    for (int instructionLength = 1; instructionLength < length; instructionLength++) {
      final char[] x = new char[instructionLength];

      for (int i = 0; i < length; i++) {
        final int p = i % instructionLength;
        final char c = barcode.charAt(i);
        if (x[p] == '\u0000') {
          x[p] = c;
        } else if (x[p] == '?') {
          x[p] = c;
        } else if (c != '?' && x[p] != c) {
          continue outer;
        }
      }
      return instructionLength;

    }
    return length;
  }

  public int minimalInstructionTotal(final List<String> barcodes) {
    return barcodes.stream()
                   .map(this::minimalInstructionCount)
                   .reduce(0, Integer::sum);
  }
}
