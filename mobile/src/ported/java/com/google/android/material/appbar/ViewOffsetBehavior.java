package com.google.android.material.appbar;

/** ViewOffsetBehavior.java */
class ViewOffsetBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior {
    private int tempLeftRightOffset;
    private int tempTopBottomOffset;
    private com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper;

    public ViewOffsetBehavior() {
        super();
        this.tempTopBottomOffset = 0;
        this.tempLeftRightOffset = 0;
    }

    public ViewOffsetBehavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tempTopBottomOffset = 0;
        this.tempLeftRightOffset = 0;
    }

    public int getLeftAndRightOffset() {
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper2 = this.viewOffsetHelper;
        if (viewOffsetHelper2 == null) {
            return 0;
        }
        int value = viewOffsetHelper2.getLeftAndRightOffset();
        return value;
    }

    public int getTopAndBottomOffset() {
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper2 = this.viewOffsetHelper;
        if (viewOffsetHelper2 == null) {
            return 0;
        }
        int value = viewOffsetHelper2.getTopAndBottomOffset();
        return value;
    }

    public boolean isHorizontalOffsetEnabled() {
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper2 = this.viewOffsetHelper;
        if (viewOffsetHelper2 == null) {
            return false;
        }
        boolean flag = viewOffsetHelper2.isHorizontalOffsetEnabled();
        if (!flag) {
            return false;
        }
        return true;
    }

    public boolean isVerticalOffsetEnabled() {
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper2 = this.viewOffsetHelper;
        if (viewOffsetHelper2 == null) {
            return false;
        }
        boolean flag = viewOffsetHelper2.isVerticalOffsetEnabled();
        if (!flag) {
            return false;
        }
        return true;
    }

    public void layoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int value) {
        coordinatorLayout.onLayoutChild(view, value);
    }

    public boolean onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int value) {
        this.layoutChild(coordinatorLayout, view, value);
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper2 = this.viewOffsetHelper;
        if (viewOffsetHelper2 != null) {
            com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper3 = this.viewOffsetHelper;
            viewOffsetHelper3.onViewLayout();
            com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper4 = this.viewOffsetHelper;
            viewOffsetHelper4.applyOffsets();
            int value2 = this.tempTopBottomOffset;
            if (value2 == 0) {
                int value3 = this.tempLeftRightOffset;
                if (value3 == 0) {
                    return true;
                }
                com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper5 = this.viewOffsetHelper;
                viewOffsetHelper5.setLeftAndRightOffset(value3);
                this.tempLeftRightOffset = 0;
                return true;
            }
            com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper6 = this.viewOffsetHelper;
            viewOffsetHelper6.setTopAndBottomOffset(value2);
            this.tempTopBottomOffset = 0;
            int value4 = this.tempLeftRightOffset;
            if (value4 == 0) {
                return true;
            }
            com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper7 = this.viewOffsetHelper;
            viewOffsetHelper7.setLeftAndRightOffset(value4);
            this.tempLeftRightOffset = 0;
            return true;
        }
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper8 = new com.google.android.material.appbar.ViewOffsetHelper(view);
        this.viewOffsetHelper = viewOffsetHelper8;
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper9 = this.viewOffsetHelper;
        viewOffsetHelper9.onViewLayout();
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper10 = this.viewOffsetHelper;
        viewOffsetHelper10.applyOffsets();
        int value5 = this.tempTopBottomOffset;
        if (value5 == 0) {
            int value6 = this.tempLeftRightOffset;
            if (value6 == 0) {
                return true;
            }
            com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper11 = this.viewOffsetHelper;
            viewOffsetHelper11.setLeftAndRightOffset(value6);
            this.tempLeftRightOffset = 0;
            return true;
        }
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper12 = this.viewOffsetHelper;
        viewOffsetHelper12.setTopAndBottomOffset(value5);
        this.tempTopBottomOffset = 0;
        int value7 = this.tempLeftRightOffset;
        if (value7 == 0) {
            return true;
        }
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper13 = this.viewOffsetHelper;
        viewOffsetHelper13.setLeftAndRightOffset(value7);
        this.tempLeftRightOffset = 0;
        return true;
    }

    public void setHorizontalOffsetEnabled(boolean flag) {
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper2 = this.viewOffsetHelper;
        if (viewOffsetHelper2 == null) {
            return;
        }
        viewOffsetHelper2.setHorizontalOffsetEnabled(flag);
    }

    public boolean setLeftAndRightOffset(int value) {
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper2 = this.viewOffsetHelper;
        if (viewOffsetHelper2 == null) {
            this.tempLeftRightOffset = value;
            return false;
        }
        return viewOffsetHelper2.setLeftAndRightOffset(value);
    }

    public boolean setTopAndBottomOffset(int value) {
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper2 = this.viewOffsetHelper;
        if (viewOffsetHelper2 == null) {
            this.tempTopBottomOffset = value;
            return false;
        }
        return viewOffsetHelper2.setTopAndBottomOffset(value);
    }

    public void setVerticalOffsetEnabled(boolean flag) {
        com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper2 = this.viewOffsetHelper;
        if (viewOffsetHelper2 == null) {
            return;
        }
        viewOffsetHelper2.setVerticalOffsetEnabled(flag);
    }
}
