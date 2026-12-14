package com.google.android.material.floatingactionbutton;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$2 implements com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size {
    final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton this$0;

    public ExtendedFloatingActionButton$2(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton) {
        this.this$0 = extendedFloatingActionButton;
    }

    public int getHeight() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        return ((android.view.View) extendedFloatingActionButton).getMeasuredHeight();
    }

    public android.view.ViewGroup.LayoutParams getLayoutParams() {
        return new android.view.ViewGroup.LayoutParams(-2, -2);
    }

    public int getPaddingEnd() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        return com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$100(extendedFloatingActionButton);
    }

    public int getPaddingStart() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        return com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$000(extendedFloatingActionButton);
    }

    public int getWidth() {
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton = this.this$0;
        int value = ((android.view.View) extendedFloatingActionButton).getMeasuredWidth();
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton2 = this.this$0;
        int value2 = extendedFloatingActionButton2.getCollapsedPadding();
        int value3 = (value2 * 2);
        int value4 = (value - value3);
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton3 = this.this$0;
        int value5 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$000(extendedFloatingActionButton3);
        int value6 = (value4 + value5);
        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton4 = this.this$0;
        int value7 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$100(extendedFloatingActionButton4);
        return (value6 + value7);
    }
}
