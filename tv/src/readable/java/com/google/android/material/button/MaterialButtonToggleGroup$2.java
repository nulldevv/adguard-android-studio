package com.google.android.material.button;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat;

/** MaterialButtonToggleGroup.java */
class MaterialButtonToggleGroup$2 extends AccessibilityDelegateCompat {
    final MaterialButtonToggleGroup this$0;

    public MaterialButtonToggleGroup$2(MaterialButtonToggleGroup this$0) {
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCollectionItemInfo(
            AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(0, 1, MaterialButtonToggleGroup.access$100(this.this$0, view), 1, false, ((MaterialButton)view).isChecked())
        );
    }
}
