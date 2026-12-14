package com.google.android.material.floatingactionbutton;

/** FloatingActionButton.java */
class FloatingActionButton$1 implements com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener {
    final com.google.android.material.floatingactionbutton.FloatingActionButton this$0;
    final com.google.android.material.floatingactionbutton.FloatingActionButton$OnVisibilityChangedListener val$listener;

    public FloatingActionButton$1(com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton, com.google.android.material.floatingactionbutton.FloatingActionButton$OnVisibilityChangedListener onVisibilityChangedListener) {
        this.this$0 = floatingActionButton;
        this.val$listener = onVisibilityChangedListener;
    }

    public void onHidden() {
        com.google.android.material.floatingactionbutton.FloatingActionButton$OnVisibilityChangedListener onVisibilityChangedListener = this.val$listener;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.this$0;
        onVisibilityChangedListener.onHidden(floatingActionButton);
    }

    public void onShown() {
        com.google.android.material.floatingactionbutton.FloatingActionButton$OnVisibilityChangedListener onVisibilityChangedListener = this.val$listener;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.this$0;
        onVisibilityChangedListener.onShown(floatingActionButton);
    }
}
