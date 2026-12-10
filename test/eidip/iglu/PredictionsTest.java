package eidip.iglu;

import static eidip.AnswerCheck.assertPrediction;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Round 1 · Part 1 · Predictions (8 P.)")
class PredictionsTest {
    @Test
    @DisplayName("Q1 constructor order and field hiding (2 P.)")
    void q1() {
        assertPrediction(Predictions.Q1, 157824058);
    }

    @Test
    @DisplayName("Q2 overloading vs. overriding (2 P.)")
    void q2() {
        assertPrediction(Predictions.Q2, -857952310);
    }

    @Test
    @DisplayName("Q3 call by value with an array (2 P.)")
    void q3() {
        assertPrediction(Predictions.Q3, -360537472);
    }

    @Test
    @DisplayName("Q4 char arithmetic (2 P.)")
    void q4() {
        assertPrediction(Predictions.Q4, 1708264968);
    }
}
