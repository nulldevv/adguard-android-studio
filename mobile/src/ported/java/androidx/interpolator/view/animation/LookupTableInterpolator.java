package androidx.interpolator.view.animation;

/** LookupTableInterpolator.java */
abstract class LookupTableInterpolator implements android.view.animation.Interpolator {
    private final float mStepSize;
    private final float[] mValues;

    public LookupTableInterpolator(float[] array) {
        this.mValues = array;
        int length = array.length;
        int value = (length + -1);
        float value2 = (float) value;
        float value3 = (1.0f / value2);
        this.mStepSize = value3;
    }

    public float getInterpolation(float value) {
        int value2 = (value == 1.0f ? 0 : value > 1.0f ? 1 : -1);
        if (value2 < 0) {
            int value3 = (value == 0.0f ? 0 : value < 0.0f ? -1 : 1);
            if (value3 > 0) {
                float[] array = this.mValues;
                int length = array.length;
                int value4 = (length + -1);
                float value5 = (float) value4;
                float value6 = (value5 * value);
                int value7 = (int) value6;
                int length2 = array.length;
                int value8 = (length2 + -2);
                int value9 = Math.min(value7, value8);
                float value10 = (float) value9;
                float value11 = this.mStepSize;
                float value12 = (value10 * value11);
                float value13 = (value - value12);
                float value14 = (value13 / value11);
                float[] array2 = this.mValues;
                float value15 = array2[value9];
                int value16 = (value9 + 1);
                float value17 = array2[value16];
                float value18 = (value17 - value15);
                float value19 = (value14 * value18);
                return (value15 + value19);
            }
            return 0.0f;
        }
        return 1.0f;
    }
}
