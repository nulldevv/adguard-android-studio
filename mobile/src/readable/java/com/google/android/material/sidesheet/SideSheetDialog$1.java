package com.google.android.material.sidesheet;

import android.view.View;

/** SideSheetDialog.java */
class SideSheetDialog$1 extends SideSheetCallback {
    final SideSheetDialog this$0;

    public SideSheetDialog$1(SideSheetDialog this$0) {
        this.this$0 = this$0;
    }

    public void onSlide(View view, float amount) {
    }

    public void onStateChanged(View view, int number) {
        if (number == 5) {
            this.this$0.cancel();
        }
    }
}
