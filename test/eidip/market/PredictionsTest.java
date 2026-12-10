package eidip.market;

import static eidip.AnswerCheck.assertPrediction;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Round 2 · Part 1 · Predictions (8 P.)")
class PredictionsTest {
    @Test
    @DisplayName("Q1 wrappers: equals vs. == (2 P.)")
    void q1() {
        assertPrediction(Predictions.Q1, 975753139);
    }

    @Test
    @DisplayName("Q2 lambdas and captured variables (2 P.)")
    void q2() {
        assertPrediction(Predictions.Q2, 1924469136);
    }

    @Test
    @DisplayName("Q3 Set.add and TreeSet (2 P.)")
    void q3() {
        assertPrediction(Predictions.Q3, 662229498);
    }

    @Test
    @DisplayName("Q4 immutable strings vs. StringBuilder (2 P.)")
    void q4() {
        assertPrediction(Predictions.Q4, -1644422926);
    }
}
