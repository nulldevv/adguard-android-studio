package com.google.android.material.appbar;

/** ViewOffsetHelper.java */
class ViewOffsetHelper {
    private boolean horizontalOffsetEnabled;
    private int layoutLeft;
    private int layoutTop;
    private int offsetLeft;
    private int offsetTop;
    private boolean verticalOffsetEnabled;
    private final android.view.View view;

    public ViewOffsetHelper(android.view.View view) {
        this.verticalOffsetEnabled = true;
        this.horizontalOffsetEnabled = true;
        this.view = view;
    }

    public void applyOffsets() {
        android.view.View view2 = this.view;
        int value = this.offsetTop;
        int value2 = view2.getTop();
        int value3 = this.layoutTop;
        int value4 = (value2 - value3);
        int value5 = (value - value4);
        androidx.core.view.ViewCompat.offsetTopAndBottom(view2, value5);
        android.view.View view3 = this.view;
        int value6 = this.offsetLeft;
        int value7 = view3.getLeft();
        int value8 = this.layoutLeft;
        int value9 = (value7 - value8);
        int value10 = (value6 - value9);
        androidx.core.view.ViewCompat.offsetLeftAndRight(view3, value10);
    }

    public int getLayoutLeft() {
        return this.layoutLeft;
    }

    public int getLayoutTop() {
        return this.layoutTop;
    }

    public int getLeftAndRightOffset() {
        return this.offsetLeft;
    }

    public int getTopAndBottomOffset() {
        return this.offsetTop;
    }

    public boolean isHorizontalOffsetEnabled() {
        return this.horizontalOffsetEnabled;
    }

    public boolean isVerticalOffsetEnabled() {
        return this.verticalOffsetEnabled;
    }

    public void onViewLayout() {
        android.view.View view2 = this.view;
        int value = view2.getTop();
        this.layoutTop = value;
        android.view.View view3 = this.view;
        int value2 = view3.getLeft();
        this.layoutLeft = value2;
    }

    public void setHorizontalOffsetEnabled(boolean flag) {
        this.horizontalOffsetEnabled = flag;
    }

    public boolean setLeftAndRightOffset(int value) {
        boolean flag = this.horizontalOffsetEnabled;
        if (!flag) {
            return false;
        }
        int value2 = this.offsetLeft;
        if (value2 == value) {
            return false;
        }
        this.offsetLeft = value;
        this.applyOffsets();
        return true;
    }

    public boolean setTopAndBottomOffset(int value) {
        boolean flag = this.verticalOffsetEnabled;
        if (!flag) {
            return false;
        }
        int value2 = this.offsetTop;
        if (value2 == value) {
            return false;
        }
        this.offsetTop = value;
        this.applyOffsets();
        return true;
    }

    public void setVerticalOffsetEnabled(boolean flag) {
        this.verticalOffsetEnabled = flag;
    }
}
