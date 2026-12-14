package com.google.android.material.floatingactionbutton;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$7 extends android.util.Property {
    public ExtendedFloatingActionButton$7(Class type, String text) {
        super(type, text);
    }

    public Float get(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int value = layoutParams.height;
        float value2 = (float) value;
        return Float.valueOf(value2);
    }

    public Object get(Object object) {
        android.view.View view = (android.view.View) object;
        Float item = this.get(view);
        return item;
    }

    public void set(android.view.View view, Float item) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int value = item.intValue();
        layoutParams.height = value;
        view.requestLayout();
    }

    public void set(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        Float item = (Float) object2;
        this.set(view, item);
    }
}
