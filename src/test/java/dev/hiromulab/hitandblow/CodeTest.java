package dev.hiromulab.hitandblow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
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

  @Test
  @DisplayName("9 を含んでも作れる")
  void containsNine() {
    Code code = new Code(List.of(9, 1, 2));
    assertEquals(List.of(9, 1, 2), code.digits());
  }

  @Test
  @DisplayName("桁数が不正時のメッセージ確認")
  void wrongDigitCountMessage() {
    IllegalArgumentException e = assertThrows(
      IllegalArgumentException.class,
      () -> new Code(List.of(1, 2)));

    assertEquals("2桁ではなく3桁にしてください", e.getMessage());
  }

  @Test
  @DisplayName("重複が存在するときのメッセージ確認")
  void duplicatedMessage() {
    IllegalArgumentException e = assertThrows(
      IllegalArgumentException.class,
      () -> new Code(List.of(1, 1, 2)));

    assertEquals("重複は許していません", e.getMessage());
  }

  @Test
  @DisplayName("指定可能数字以外を入力されたときのメッセージ確認")
  void outOfRangeMessage() {
    IllegalArgumentException e = assertThrows(
      IllegalArgumentException.class,
      () -> new Code(List.of(1, 2, 10)));

    assertEquals("指定できる数字は0~9です", e.getMessage());
  }

  @Test
  @DisplayName("あとで元のリストを変えても Code の中身は変わらない")
  void changingOriginalListDoesNotChangeCode() {
    List<Integer> list = new ArrayList<>(List.of(1, 2, 3));
    Code code = new Code(list);
    list.add(4);
    assertEquals(List.of(1, 2, 3), code.digits());
  }

  @Test
  @DisplayName("Code から受け取ったリストに足そうとすると例外になる")
  void digitsCannotBeChanged() {
    Code code = new Code(new ArrayList<>(List.of(1, 2, 3)));
    assertThrows(UnsupportedOperationException.class, () -> code.digits().add(4));
  }
}
