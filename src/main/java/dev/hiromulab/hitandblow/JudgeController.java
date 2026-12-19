package dev.hiromulab.hitandblow;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@RestController
public class JudgeController {
  @GetMapping("/judge/sample")
  public GuessResult getJudge() {
    Code answer = new Code(List.of(5, 2, 4));
    Code guess = new Code(List.of(5, 4, 2));
    GuessResult result = GameLogic.judge(answer, guess);
    return result;
  }
}