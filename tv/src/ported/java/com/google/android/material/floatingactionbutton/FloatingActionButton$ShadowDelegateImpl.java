package com.google.android.material.floatingactionbutton;

/** FloatingActionButton.java */
class FloatingActionButton$ShadowDelegateImpl implements com.google.android.material.shadow.ShadowViewDelegate {
    final com.google.android.material.floatingactionbutton.FloatingActionButton this$0;

    public FloatingActionButton$ShadowDelegateImpl(com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton) {
        this.this$0 = floatingActionButton;
    }

    public float getRadius() {
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.this$0;
        int value = floatingActionButton.getSizeDimension();
        float value2 = (float) value;
        return (value2 / 2.0f);
    }

    public boolean isCompatPaddingEnabled() {
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.this$0;
        return floatingActionButton.compatPadding;
    }

    public void setBackgroundDrawable(android.graphics.drawable.Drawable drawable) {
        if (drawable == null) {
            return;
        }
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.this$0;
        com.google.android.material.floatingactionbutton.FloatingActionButton.access$101(floatingActionButton, drawable);
    }

    public void setShadowPadding(int value, int value2, int value3, int value4) {
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.this$0;
        android.graphics.Rect rect = floatingActionButton.shadowPadding;
        rect.set(value, value2, value3, value4);
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton2 = this.this$0;
        int value5 = com.google.android.material.floatingactionbutton.FloatingActionButton.access$000(floatingActionButton2);
        int value6 = (value + value5);
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton3 = this.this$0;
        int value7 = com.google.android.material.floatingactionbutton.FloatingActionButton.access$000(floatingActionButton3);
        int value8 = (value2 + value7);
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton4 = this.this$0;
        int value9 = com.google.android.material.floatingactionbutton.FloatingActionButton.access$000(floatingActionButton4);
        int value10 = (value3 + value9);
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton5 = this.this$0;
        int value11 = com.google.android.material.floatingactionbutton.FloatingActionButton.access$000(floatingActionButton5);
        int value12 = (value4 + value11);
        ((android.view.View) floatingActionButton2).setPadding(value6, value8, value10, value12);
    }
}
