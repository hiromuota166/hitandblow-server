package dev.hiromulab.hitandblow;

import java.util.List;

class Code {
  private final List<Integer> digits;

  Code(List<Integer> digits) {
    if (digits.size() != 3) {
      throw new IllegalArgumentException();
    } else {
      this.digits = digits;
    }
  }

  List<Integer> digits() {
    return digits;
  }
}