public class Calculator {
    public int[] thresholdFilter(double[] input, double threshold) {
        if (input == null) return null;

        int[] result = new int[input.length];
        for (int i = 0; i < input.length; i++) {
            if (input[i] >= threshold) {
                result[i] = 1;
            } else {
                result[i] = 0;
            }
        }
        return result;
    }
}