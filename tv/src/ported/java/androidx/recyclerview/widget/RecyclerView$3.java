package androidx.recyclerview.widget;

/** RecyclerView.java */
final class RecyclerView$3 implements android.view.animation.Interpolator {
    public RecyclerView$3() {}

    public float getInterpolation(float value) {
        float value2 = (value - 1.0f);
        float value3 = (value2 * value2);
        float value4 = (value3 * value2);
        float value5 = (value4 * value2);
        float value6 = (value5 * value2);
        return (value6 + 1.0f);
    }
}
