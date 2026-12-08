package dev.hiromulab.hitandblow;

import java.util.List;

class Code {
  private final List<Integer> digits;
  static final int DIGIT_COUNT = 3;

  Code(List<Integer> digits) {
    int size = digits.size();
    if (size != DIGIT_COUNT) {
      throw new IllegalArgumentException("%d桁ではなく%d桁にしてください".formatted(size, DIGIT_COUNT));
    }
    this.digits = List.copyOf(digits);
  }

  List<Integer> digits() {
    return digits;
  }
}