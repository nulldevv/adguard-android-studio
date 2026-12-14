package androidx.recyclerview.widget;

/** ItemTouchHelper.java */
final class ItemTouchHelper$Callback$1 implements android.view.animation.Interpolator {
    public ItemTouchHelper$Callback$1() {}

    public float getInterpolation(float value) {
        float value2 = (value * value);
        float value3 = (value2 * value);
        float value4 = (value3 * value);
        return (value4 * value);
    }
}
