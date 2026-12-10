package dev.hiromulab.hitandblow;

import java.util.List;
import java.util.Set;

class Code {
  private final List<Integer> digits;
  static final int DIGIT_COUNT = 3;

  Code(List<Integer> digits) {
    Code.digitsCheck(digits);
    this.digits = List.copyOf(digits);
  }

  List<Integer> digits() {
    return digits;
  }

  private static void digitsCheck(List<Integer> digits) {
    int size = digits.size();
    Set<Integer> kinds = Set.copyOf(digits);
    int kindsSize = kinds.size();

    if (size != DIGIT_COUNT) {
      throw new IllegalArgumentException("%d桁ではなく%d桁にしてください".formatted(size, DIGIT_COUNT));
    }
    if (kindsSize != DIGIT_COUNT) {
      throw new IllegalArgumentException("重複は許していません");
    }
    for (int digit : digits) {
      if ( digit < 0 || 9 < digit) {
        throw new IllegalArgumentException("指定できる数字は0~9です");
      }
    }
  }
}