package eidip;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Pattern;

/** Shared helpers for the public tests. Answers are stored as hashes so the tests do not spoil them. */
public final class AnswerCheck {
    private static final Pattern LOOP = Pattern.compile("\\b(for|while)\\b");

    private AnswerCheck() {
    }

    public static String normalize(String answer) {
        return answer.trim().replaceAll("\\s+", " ").toLowerCase();
    }

    public static void assertPrediction(String answer, int expectedHash) {
        assertFalse(answer.isBlank(), "No answer yet.");
        assertEquals(expectedHash, ("pingu-" + normalize(answer)).hashCode(),
                "Not correct yet. Trace the snippet again on paper.");
    }

    public static void assertNoLoops(String sourcePath) {
        String code;
        try {
            code = Files.readString(Path.of(sourcePath));
        } catch (IOException e) {
            throw new AssertionError("Cannot read " + sourcePath, e);
        }
        String withoutComments = code
                .replaceAll("(?s)/\\*.*?\\*/", "")
                .replaceAll("//[^\\n]*", "")
                .replaceAll("\"(\\\\.|[^\"\\\\])*\"", "\"\"");
        assertFalse(LOOP.matcher(withoutComments).find(),
                sourcePath + " must not contain for or while loops. Use recursion.");
    }
}
