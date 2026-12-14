package androidx.constraintlayout.core.motion.utils;

/** SplineSet.java */
class SplineSet$CoreSpline extends androidx.constraintlayout.core.motion.utils.SplineSet {
    long start;
    String type;

    public SplineSet$CoreSpline(String text, long value) {
        super();
        this.type = text;
        this.start = value;
    }

    public void setProperty(androidx.constraintlayout.core.motion.utils.TypedValues typedValues, float value) {
        String text = this.type;
        int value2 = typedValues.getId(text);
        float value3 = this.get(value);
        typedValues.setValue(value2, value3);
    }
}
