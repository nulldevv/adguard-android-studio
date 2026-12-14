package com.google.android.material.floatingactionbutton;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$1 implements com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size {
    final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton this$0;

    public ExtendedFloatingActionButton$1(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton) {
        this.this$0 = extendedFloatingActionButton;
    }

    public int getHeight() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        return extendedFloatingActionButton.getCollapsedSize();
    }

    public android.view.ViewGroup.LayoutParams getLayoutParams() {
        int value = this.getWidth();
        int value2 = this.getHeight();
        return new android.view.ViewGroup.LayoutParams(value, value2);
    }

    public int getPaddingEnd() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        return extendedFloatingActionButton.getCollapsedPadding();
    }

    public int getPaddingStart() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        return extendedFloatingActionButton.getCollapsedPadding();
    }

    public int getWidth() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        return extendedFloatingActionButton.getCollapsedSize();
    }
}
