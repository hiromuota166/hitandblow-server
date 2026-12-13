package dev.hiromulab.hitandblow;

class GuessResult {
  private final int hit;
  private final int blow;

  GuessResult(int hit, int blow) {
    this.hit = hit;
    this.blow = blow;
  }

  int hit() {
    return hit;
  }

  int blow() {
    return blow;
  }
}
