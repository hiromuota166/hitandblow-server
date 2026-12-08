package dev.hiromulab.hitandblow;

import java.util.List;

class Code {
  private final List<Integer> digits;

  Code(List<Integer> digits) {
    int size = digits.size();
    if (size != 3) {
      throw new IllegalArgumentException("%d桁ではなく3桁にしてください".formatted(size));
    }
    this.digits = List.copyOf(digits);
  }

  List<Integer> digits() {
    return digits;
  }
}