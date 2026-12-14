package androidx.transition;

/** PathMotion.java */
public abstract class PathMotion {
    public PathMotion() {}

    public PathMotion(android.content.Context context, android.util.AttributeSet attributeSet) {}

    public abstract android.graphics.Path getPath(float value, float value2, float value3, float value4);
}
