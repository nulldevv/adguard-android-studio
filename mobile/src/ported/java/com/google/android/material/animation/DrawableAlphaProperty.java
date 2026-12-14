package com.google.android.material.animation;

/** DrawableAlphaProperty.java */
public class DrawableAlphaProperty extends android.util.Property {
    public static final android.util.Property DRAWABLE_ALPHA_COMPAT;
    private final java.util.WeakHashMap alphaCache;

    static {
        com.google.android.material.animation.DrawableAlphaProperty drawableAlphaProperty = new com.google.android.material.animation.DrawableAlphaProperty();
        DRAWABLE_ALPHA_COMPAT = drawableAlphaProperty;
    }

    private DrawableAlphaProperty() {
        super(Integer.class, "drawableAlphaCompat");
        java.util.WeakHashMap weakHashMap = new java.util.WeakHashMap();
        this.alphaCache = weakHashMap;
    }

    public Integer get(android.graphics.drawable.Drawable drawable) {
        int value = drawable.getAlpha();
        return Integer.valueOf(value);
    }

    public Object get(Object object) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        Integer integer = this.get(drawable);
        return integer;
    }

    public void set(android.graphics.drawable.Drawable drawable, Integer integer) {
        int value = integer.intValue();
        drawable.setAlpha(value);
    }

    public void set(Object object, Object object2) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        Integer integer = (Integer) object2;
        this.set(drawable, integer);
    }
}
