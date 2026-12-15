package com.google.android.material.snackbar;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$4 extends AccessibilityDelegateCompat {
    final BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$4(BaseTransientBottomBar this$0) {
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.addAction(1048576);
        accessibilityNodeInfoCompat.setDismissable(true);
    }

    public boolean performAccessibilityAction(View view, int number, Bundle bundle) {
        if (number == 1048576) {
            this.this$0.dismiss();
            return true;
        } else {
            return super.performAccessibilityAction(view, number, bundle);
        }
    }
}
