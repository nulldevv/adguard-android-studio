package androidx.transition;

/** ObjectAnimatorUtils.java */
class ObjectAnimatorUtils {
    private ObjectAnimatorUtils() {}

    public static android.animation.ObjectAnimator ofPointF(Object object, android.util.Property property, android.graphics.Path path) {
        return android.animation.ObjectAnimator.ofObject(object, property, (android.animation.TypeConverter) null, path);
    }
}
