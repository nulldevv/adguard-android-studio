package androidx.dynamicanimation.animation;

/** FloatPropertyCompat.java */
public abstract class FloatPropertyCompat {
    final String mPropertyName;

    public FloatPropertyCompat(String text) {
        this.mPropertyName = text;
    }

    public static androidx.dynamicanimation.animation.FloatPropertyCompat createFloatPropertyCompat(android.util.FloatProperty floatProperty) {
        String text = ((android.util.Property) floatProperty).getName();
        androidx.dynamicanimation.animation.FloatPropertyCompat$1 item = new androidx.dynamicanimation.animation.FloatPropertyCompat$1(text, floatProperty);
        return item;
    }

    public abstract float getValue(Object object);

    public abstract void setValue(Object object, float value);
}
