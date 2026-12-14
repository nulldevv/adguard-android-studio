package com.google.android.material.progressindicator;

/** DrawableWithAnimatedVisibilityChange.java */
class DrawableWithAnimatedVisibilityChange$3 extends android.util.Property {
    public DrawableWithAnimatedVisibilityChange$3(Class type, String text) {
        super(type, text);
    }

    public Float get(com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange) {
        float value = drawableWithAnimatedVisibilityChange.getGrowFraction();
        return Float.valueOf(value);
    }

    public Object get(Object object) {
        com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = (com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) object;
        Float item = this.get(drawableWithAnimatedVisibilityChange);
        return item;
    }

    public void set(com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange, Float item) {
        float value = item.floatValue();
        drawableWithAnimatedVisibilityChange.setGrowFraction(value);
    }

    public void set(Object object, Object object2) {
        com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = (com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) object;
        Float item = (Float) object2;
        this.set(drawableWithAnimatedVisibilityChange, item);
    }
}
