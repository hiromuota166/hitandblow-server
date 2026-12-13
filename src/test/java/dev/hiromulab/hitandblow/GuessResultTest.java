package dev.hiromulab.hitandblow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GuessResultTest {

    @Test
    @DisplayName("hit と blow を取り出せる")
    void accessors() {
        GuessResult result = new GuessResult(1, 2);
        assertEquals(1, result.hit());
        assertEquals(2, result.blow());
    }

    @Test
    @DisplayName("中身が同じなら等しい")
    void sameValuesAreEqual() {
        assertEquals(new GuessResult(1, 2), new GuessResult(1, 2));
    }

    @Test
    @DisplayName("中身が違えば等しくない")
    void differentValuesAreNotEqual() {
        assertNotEquals(new GuessResult(1, 2), new GuessResult(2, 1));
    }
}