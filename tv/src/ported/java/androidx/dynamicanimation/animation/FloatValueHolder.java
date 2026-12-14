package androidx.dynamicanimation.animation;

/** FloatValueHolder.java */
public final class FloatValueHolder {
    private float mValue;

    public FloatValueHolder() {
        this.mValue = 0.0f;
    }

    public FloatValueHolder(float value) {
        this.mValue = 0.0f;
        this.setValue(value);
    }

    public float getValue() {
        return this.mValue;
    }

    public void setValue(float value) {
        this.mValue = value;
    }
}
