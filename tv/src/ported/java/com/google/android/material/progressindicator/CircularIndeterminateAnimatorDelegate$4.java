package com.google.android.material.progressindicator;

/** CircularIndeterminateAnimatorDelegate.java */
class CircularIndeterminateAnimatorDelegate$4 extends android.util.Property {
    public CircularIndeterminateAnimatorDelegate$4(Class type, String text) {
        super(type, text);
    }

    public Float get(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate) {
        float value = com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$300(circularIndeterminateAnimatorDelegate);
        return Float.valueOf(value);
    }

    public Object get(Object object) {
        com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = (com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) object;
        Float item = this.get(circularIndeterminateAnimatorDelegate);
        return item;
    }

    public void set(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate, Float item) {
        float value = item.floatValue();
        com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$400(circularIndeterminateAnimatorDelegate, value);
    }

    public void set(Object object, Object object2) {
        com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = (com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) object;
        Float item = (Float) object2;
        this.set(circularIndeterminateAnimatorDelegate, item);
    }
}
