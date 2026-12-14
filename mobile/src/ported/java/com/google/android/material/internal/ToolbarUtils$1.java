package com.google.android.material.internal;

/** ToolbarUtils.java */
class ToolbarUtils$1 implements java.util.Comparator {
    public ToolbarUtils$1() {}

    public int compare(android.view.View view, android.view.View view2) {
        int value = view.getTop();
        int value2 = view2.getTop();
        return (value - value2);
    }

    public int compare(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        android.view.View view2 = (android.view.View) object2;
        return this.compare(view, view2);
    }
}
