package androidx.dynamicanimation.animation;

import android.util.FloatProperty;

/** FloatPropertyCompat.java */
final class FloatPropertyCompat$1 extends FloatPropertyCompat {
    final FloatProperty val$property;

    public FloatPropertyCompat$1(String text, FloatProperty val$property) {
        super(text);
        this.val$property = val$property;
    }

    public float getValue(Object value) {
        return (Float)this.val$property.get(value);
    }

    public void setValue(Object value, float amount) {
        this.val$property.setValue(value, amount);
    }
}
