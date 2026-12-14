package com.google.android.material.progressindicator;

/** LinearIndeterminateContiguousAnimatorDelegate.java */
class LinearIndeterminateContiguousAnimatorDelegate$2 extends android.util.Property {
    public LinearIndeterminateContiguousAnimatorDelegate$2(Class type, String text) {
        super(type, text);
    }

    public Float get(com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate) {
        float value = com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.access$300(linearIndeterminateContiguousAnimatorDelegate);
        return Float.valueOf(value);
    }

    public Object get(Object object) {
        com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate = (com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate) object;
        Float item = this.get(linearIndeterminateContiguousAnimatorDelegate);
        return item;
    }

    public void set(com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate, Float item) {
        float value = item.floatValue();
        linearIndeterminateContiguousAnimatorDelegate.setAnimationFraction(value);
    }

    public void set(Object object, Object object2) {
        com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate = (com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate) object;
        Float item = (Float) object2;
        this.set(linearIndeterminateContiguousAnimatorDelegate, item);
    }
}
