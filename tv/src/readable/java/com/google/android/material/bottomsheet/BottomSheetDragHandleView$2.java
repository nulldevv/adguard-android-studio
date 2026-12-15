package com.google.android.material.bottomsheet;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;

/** BottomSheetDragHandleView.java */
class BottomSheetDragHandleView$2 extends AccessibilityDelegateCompat {
    final BottomSheetDragHandleView this$0;

    public BottomSheetDragHandleView$2(BottomSheetDragHandleView this$0) {
        this.this$0 = this$0;
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            BottomSheetDragHandleView.access$100(this.this$0);
        }
    }
}
