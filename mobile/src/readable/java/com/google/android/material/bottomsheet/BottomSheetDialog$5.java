package com.google.android.material.bottomsheet;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback;

/** BottomSheetDialog.java */
class BottomSheetDialog$5 extends BottomSheetBehavior$BottomSheetCallback {
    final BottomSheetDialog this$0;

    public BottomSheetDialog$5(BottomSheetDialog this$0) {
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
