package com.google.android.material.sidesheet;

/** SheetDelegate.java */
abstract class SheetDelegate {
    public SheetDelegate() {}

    public abstract int calculateInnerMargin(android.view.ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float calculateSlideOffset(int value);

    public abstract int calculateTargetStateOnViewReleased(android.view.View view, float value, float value2);

    public abstract int getExpandedOffset();

    public abstract int getHiddenOffset();

    public abstract int getOuterEdge(android.view.View view);

    public abstract int getSheetEdge();

    public abstract boolean isSettling(android.view.View view, int value, boolean flag);

    public abstract boolean shouldHide(android.view.View view, float value);

    public abstract void updateCoplanarSiblingLayoutParams(android.view.ViewGroup.MarginLayoutParams marginLayoutParams, int value, int value2);
}
