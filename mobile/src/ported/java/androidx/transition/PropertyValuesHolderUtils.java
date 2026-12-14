package androidx.transition;

/** PropertyValuesHolderUtils.java */
class PropertyValuesHolderUtils {
    private PropertyValuesHolderUtils() {}

    public static android.animation.PropertyValuesHolder ofPointF(android.util.Property property, android.graphics.Path path) {
        return android.animation.PropertyValuesHolder.ofObject(property, (android.animation.TypeConverter) null, path);
    }
}
