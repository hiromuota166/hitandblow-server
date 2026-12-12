package dev.hiromulab.hitandblow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CodeTest {
  @Test
  @DisplayName("3桁なら作れる")
  void threeDigits() {
      Code code = new Code(List.of(1, 2, 3));
      assertEquals(List.of(1, 2, 3), code.digits());
  }

  @Test
  @DisplayName("2桁だと例外")
  void twoDigits() {
      assertThrows(IllegalArgumentException.class, () -> new Code(List.of(1, 2)));
  }

  @Test
  @DisplayName("4桁だと例外")
  void fourDigits() {
      assertThrows(IllegalArgumentException.class, () -> new Code(List.of(1, 2, 3, 4)));
  }

  @Test
  @DisplayName("0 を含んでも作れる")
  void containsZero() {
      Code code = new Code(List.of(0, 1, 2));
      assertEquals(List.of(0, 1, 2), code.digits());
  }

  @Test
  @DisplayName("同じ数字があると例外")
  void duplicated() {
      assertThrows(IllegalArgumentException.class, () -> new Code(List.of(1, 1, 2)));
  }

  @Test
  @DisplayName("10 以上があると例外")
  void tooLarge() {
      assertThrows(IllegalArgumentException.class, () -> new Code(List.of(1, 2, 10)));
  }

  @Test
  @DisplayName("マイナスがあると例外")
  void negative() {
      assertThrows(IllegalArgumentException.class, () -> new Code(List.of(-1, 2, 3)));
  }
}