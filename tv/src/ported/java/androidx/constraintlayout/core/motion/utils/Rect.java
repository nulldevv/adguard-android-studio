package androidx.constraintlayout.core.motion.utils;

/** Rect.java */
public class Rect {
    public int bottom;
    public int left;
    public int right;
    public int top;

    public Rect() {}

    public int height() {
        int value = this.bottom;
        int value2 = this.top;
        return (value - value2);
    }

    public int width() {
        int value = this.right;
        int value2 = this.left;
        return (value - value2);
    }
}
