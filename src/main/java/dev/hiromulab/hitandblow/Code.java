package dev.hiromulab.hitandblow;

import java.util.List;
import java.util.Set;

class Code {
  private final List<Integer> digits;
  static final int DIGIT_COUNT = 3;
  static final int DIGIT_VALUE_MIN = 0;
  static final int DIGIT_VALUE_MAX = 9;

  Code(List<Integer> digits) {
    checkDigits(digits);
    this.digits = List.copyOf(digits);
  }

  List<Integer> digits() {
    return digits;
  }

  private static void checkDigits(List<Integer> digits) {
    int size = digits.size();
    if (size != DIGIT_COUNT) {
      throw new IllegalArgumentException("%d桁ではなく%d桁にしてください".formatted(size, DIGIT_COUNT));
    }

    Set<Integer> kinds = Set.copyOf(digits);
    int kindsSize = kinds.size();

    if (kindsSize != DIGIT_COUNT) {
      throw new IllegalArgumentException("重複は許していません");
    }
    for (int digit : digits) {
      if ( digit < DIGIT_VALUE_MIN || DIGIT_VALUE_MAX < digit) {
        throw new IllegalArgumentException("指定できる数字は0~9です");
      }
    }
  }
}