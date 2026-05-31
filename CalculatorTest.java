import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    private final Calculator javaCalc = new Calculator();
    private final NativeCalculator nativeCalc = new NativeCalculator();

    @Test
    void testFiltering() {
        double[] input = {12.5, 3.1, 5.0, 1.2, 8.8};
        double threshold = 5.0;
        int[] expected = {1, 0, 1, 0, 1}; // Что должно получиться

        assertArrayEquals(expected, javaCalc.thresholdFilter(input, threshold));

        assertArrayEquals(expected, nativeCalc.thresholdFilter(input, threshold));
    }

    @Test
    void testNullCase() {
        assertNull(javaCalc.thresholdFilter(null, 5.0));
        assertNull(nativeCalc.thresholdFilter(null, 5.0));
    }
}