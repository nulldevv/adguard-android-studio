package com.google.android.material.floatingactionbutton;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$8 extends android.util.Property {
    public ExtendedFloatingActionButton$8(Class type, String text) {
        super(type, text);
    }

    public Float get(android.view.View view) {
        int value = androidx.core.view.ViewCompat.getPaddingStart(view);
        float value2 = (float) value;
        return Float.valueOf(value2);
    }

    public Object get(Object object) {
        android.view.View view = (android.view.View) object;
        Float item = this.get(view);
        return item;
    }

    public void set(android.view.View view, Float item) {
        int value = item.intValue();
        int value2 = view.getPaddingTop();
        int value3 = androidx.core.view.ViewCompat.getPaddingEnd(view);
        int value4 = view.getPaddingBottom();
        androidx.core.view.ViewCompat.setPaddingRelative(view, value, value2, value3, value4);
    }

    public void set(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        Float item = (Float) object2;
        this.set(view, item);
    }
}
