public class NativeCalculator {
    static {
        System.loadLibrary("nativecalc");
    }

    public native int[] thresholdFilter(double[] input, double threshold);
}