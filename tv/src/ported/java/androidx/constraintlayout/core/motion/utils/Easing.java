package androidx.constraintlayout.core.motion.utils;

/** Easing.java */
public class Easing {
    private static final String ACCELERATE = "cubic(0.4, 0.05, 0.8, 0.7)";
    private static final String ACCELERATE_NAME = "accelerate";
    private static final String DECELERATE = "cubic(0.0, 0.0, 0.2, 0.95)";
    private static final String DECELERATE_NAME = "decelerate";
    private static final String LINEAR = "cubic(1, 1, 0, 0)";
    private static final String LINEAR_NAME = "linear";
    public static String[] NAMED_EASING = null;
    private static final String STANDARD = "cubic(0.4, 0.0, 0.2, 1)";
    private static final String STANDARD_NAME = "standard";
    static androidx.constraintlayout.core.motion.utils.Easing sDefault;
    String str;

    static {
        androidx.constraintlayout.core.motion.utils.Easing easing = new androidx.constraintlayout.core.motion.utils.Easing();
        sDefault = easing;
        String[] array = new String[] {"standard", "accelerate", "decelerate", "linear"};
        NAMED_EASING = array;
    }

    public Easing() {
        this.str = "identity";
    }

    public static Easing getInterpolator(String text) {
        if (text == null) return null;
        if (text.startsWith("cubic")) return new Easing$CubicEasing(text);
        if (text.startsWith("spline")) return new StepCurve(text);
        if (text.startsWith("Schlick")) return new Schlick(text);
        switch (text) {
            case ACCELERATE_NAME: return new Easing$CubicEasing(ACCELERATE);
            case DECELERATE_NAME: return new Easing$CubicEasing(DECELERATE);
            case LINEAR_NAME: return new Easing$CubicEasing(LINEAR);
            case STANDARD_NAME: return new Easing$CubicEasing(STANDARD);
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or "
                        + java.util.Arrays.toString(NAMED_EASING));
                return sDefault;
        }
    }

    public double get(double value) {
        return value;
    }

    public double getDiff(double value) {
        return 1.0d;
    }

    public String toString() {
        return this.str;
    }
}
