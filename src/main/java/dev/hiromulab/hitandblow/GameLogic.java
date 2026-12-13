package dev.hiromulab.hitandblow;

import java.util.List;

class GameLogic {
  static GuessResult judge(Code answer, Code guess) {
    List<Integer> answerDigits = answer.digits();
    List<Integer> guessDigits = guess.digits();
    int hit = 0;
    int blow = 0;
    for (int i = 0; i < Code.DIGIT_COUNT; i++) {
      int answerDigit = answerDigits.get(i);
      for (int j = 0; j < Code.DIGIT_COUNT; j++) {
        int guessDigit = guessDigits.get(j);
        if (answerDigit == guessDigit && i == j) {
          hit += 1;
        } else if (answerDigit == guessDigit) {
          blow += 1;
        }
      }
    }
    return new GuessResult(hit, blow);
  }
}
