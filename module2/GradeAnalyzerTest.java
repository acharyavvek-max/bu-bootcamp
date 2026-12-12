
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;

public class GradeAnalyzerTest {

    @Test
    void testAverageMultipleScores() {
        ArrayList<Integer> scores =
                new ArrayList<>(Arrays.asList(80, 90, 100));
        assertEquals(90.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void testAverageEmptyList() {
        ArrayList<Integer> scores = new ArrayList<>();
        assertEquals(0.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void testAverageSingleScore() {
        ArrayList<Integer> scores =
                new ArrayList<>(Arrays.asList(85));
        assertEquals(85.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void testAverageAllZeros() {
        ArrayList<Integer> scores =
                new ArrayList<>(Arrays.asList(0, 0, 0));
        assertEquals(0.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void testAverageFractionalResult() {
        ArrayList<Integer> scores =
                new ArrayList<>(Arrays.asList(80, 81));
        assertEquals(80.5, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void testAverageTenScores() {
        ArrayList<Integer> scores = new ArrayList<>(
                Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90, 100));
        assertEquals(55.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }
}

