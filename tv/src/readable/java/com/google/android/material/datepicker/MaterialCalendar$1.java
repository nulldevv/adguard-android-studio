package com.google.android.material.datepicker;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** MaterialCalendar.java */
class MaterialCalendar$1 extends AccessibilityDelegateCompat {
    final MaterialCalendar this$0;

    public MaterialCalendar$1(MaterialCalendar this$0) {
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCollectionInfo(null);
    }
}
