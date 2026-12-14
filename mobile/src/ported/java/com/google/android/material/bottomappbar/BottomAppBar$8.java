package com.google.android.material.bottomappbar;

/** BottomAppBar.java */
class BottomAppBar$8 implements Runnable {
    final com.google.android.material.bottomappbar.BottomAppBar this$0;
    final androidx.appcompat.widget.ActionMenuView val$actionMenuView;
    final int val$fabAlignmentMode;
    final boolean val$fabAttached;

    public BottomAppBar$8(com.google.android.material.bottomappbar.BottomAppBar bottomAppBar, androidx.appcompat.widget.ActionMenuView actionMenuView, int value, boolean flag) {
        this.this$0 = bottomAppBar;
        this.val$actionMenuView = actionMenuView;
        this.val$fabAlignmentMode = value;
        this.val$fabAttached = flag;
    }

    public void run() {
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.val$actionMenuView;
        com.google.android.material.bottomappbar.BottomAppBar bottomAppBar = this.this$0;
        int value = this.val$fabAlignmentMode;
        boolean flag = this.val$fabAttached;
        int value2 = bottomAppBar.getActionMenuViewTranslationX(actionMenuView, value, flag);
        float value3 = (float) value2;
        ((android.view.View) actionMenuView).setTranslationX(value3);
    }
}
