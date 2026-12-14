package com.google.android.material.progressindicator;

/** LinearIndeterminateDisjointAnimatorDelegate.java */
class LinearIndeterminateDisjointAnimatorDelegate$3 extends android.util.Property {
    public LinearIndeterminateDisjointAnimatorDelegate$3(Class type, String text) {
        super(type, text);
    }

    public Float get(com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate) {
        float value = com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.access$300(linearIndeterminateDisjointAnimatorDelegate);
        return Float.valueOf(value);
    }

    public Object get(Object object) {
        com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate = (com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) object;
        Float item = this.get(linearIndeterminateDisjointAnimatorDelegate);
        return item;
    }

    public void set(com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate, Float item) {
        float value = item.floatValue();
        linearIndeterminateDisjointAnimatorDelegate.setAnimationFraction(value);
    }

    public void set(Object object, Object object2) {
        com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate = (com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) object;
        Float item = (Float) object2;
        this.set(linearIndeterminateDisjointAnimatorDelegate, item);
    }
}
