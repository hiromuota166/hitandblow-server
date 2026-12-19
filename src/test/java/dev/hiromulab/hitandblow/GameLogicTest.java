package dev.hiromulab.hitandblow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GameLogicTest {
  private final Code answer = new Code(List.of(5, 2, 4));

  @Test
  @DisplayName("全部同じなら 3 Hit")
  void allHit() {
      GuessResult result = GameLogic.judge(answer, new Code(List.of(5, 2, 4)));
      assertEquals(new GuessResult(3, 0), result);
  }

  @Test
  @DisplayName("1つもかぶらなければ 0 Hit 0 Blow")
  void nothing() {
      GuessResult result = GameLogic.judge(answer, new Code(List.of(0, 9, 1)));
      assertEquals(new GuessResult(0, 0), result);
  }

  @Test
  @DisplayName("場所が全部違えば 3 Blow")
  void allBlow() {
      GuessResult result = GameLogic.judge(answer, new Code(List.of(2, 4, 5)));
      assertEquals(new GuessResult(0, 3), result);
  }

  @Test
  @DisplayName("Hit と Blow がまざる")
  void hitAndBlow() {
      GuessResult result = GameLogic.judge(answer, new Code(List.of(5, 4, 2)));
      assertEquals(new GuessResult(1, 2), result);
  }

  @Test
  @DisplayName("Hit と Blow と はずれ がまざる")
  void hitBlowAndMiss() {
      GuessResult result = GameLogic.judge(answer, new Code(List.of(2, 0, 4)));
      assertEquals(new GuessResult(1, 1), result);
  }
}