package com.google.android.material.progressindicator;

/** CircularIndeterminateAnimatorDelegate.java */
class CircularIndeterminateAnimatorDelegate$3 extends android.util.Property {
    public CircularIndeterminateAnimatorDelegate$3(Class type, String text) {
        super(type, text);
    }

    public Float get(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate) {
        float value = com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$200(circularIndeterminateAnimatorDelegate);
        return Float.valueOf(value);
    }

    public Object get(Object object) {
        com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = (com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) object;
        Float item = this.get(circularIndeterminateAnimatorDelegate);
        return item;
    }

    public void set(com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate, Float item) {
        float value = item.floatValue();
        circularIndeterminateAnimatorDelegate.setAnimationFraction(value);
    }

    public void set(Object object, Object object2) {
        com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = (com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) object;
        Float item = (Float) object2;
        this.set(circularIndeterminateAnimatorDelegate, item);
    }
}
