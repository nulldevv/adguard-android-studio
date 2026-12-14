package androidx.constraintlayout.core.motion.utils;

/** FloatRect.java */
public class FloatRect {
    public float bottom;
    public float left;
    public float right;
    public float top;

    public FloatRect() {}

    public final float centerX() {
        float value = this.left;
        float value2 = this.right;
        float value3 = (value + value2);
        return (value3 * 0.5f);
    }

    public final float centerY() {
        float value = this.top;
        float value2 = this.bottom;
        float value3 = (value + value2);
        return (value3 * 0.5f);
    }
}
