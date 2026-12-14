package com.google.android.material.progressindicator;

/** DeterminateDrawable.java */
class DeterminateDrawable$1 extends androidx.dynamicanimation.animation.FloatPropertyCompat {
    public DeterminateDrawable$1(String text) {
        super(text);
    }

    public float getValue(com.google.android.material.progressindicator.DeterminateDrawable determinateDrawable) {
        float value = com.google.android.material.progressindicator.DeterminateDrawable.access$000(determinateDrawable);
        return (value * 10000.0f);
    }

    public float getValue(Object object) {
        com.google.android.material.progressindicator.DeterminateDrawable determinateDrawable = (com.google.android.material.progressindicator.DeterminateDrawable) object;
        return this.getValue(determinateDrawable);
    }

    public void setValue(com.google.android.material.progressindicator.DeterminateDrawable determinateDrawable, float value) {
        float value2 = (value / 10000.0f);
        com.google.android.material.progressindicator.DeterminateDrawable.access$100(determinateDrawable, value2);
    }

    public void setValue(Object object, float value) {
        com.google.android.material.progressindicator.DeterminateDrawable determinateDrawable = (com.google.android.material.progressindicator.DeterminateDrawable) object;
        this.setValue(determinateDrawable, value);
    }
}
