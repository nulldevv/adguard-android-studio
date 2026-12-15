package com.google.android.material.bottomappbar;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton$OnVisibilityChangedListener;

/** BottomAppBar.java */
class BottomAppBar$5 extends FloatingActionButton$OnVisibilityChangedListener {
    final BottomAppBar this$0;
    final int val$targetMode;

    public BottomAppBar$5(BottomAppBar this$0, int val$targetMode) {
        this.this$0 = this$0;
        this.val$targetMode = val$targetMode;
    }

    public void onHidden(FloatingActionButton floatingActionButton) {
        floatingActionButton.setTranslationX(BottomAppBar.access$1900(this.this$0, this.val$targetMode));
        floatingActionButton.show(new BottomAppBar$5$1(this));
    }
}
