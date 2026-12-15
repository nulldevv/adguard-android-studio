package com.google.android.material.sidesheet;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** SheetDialog.java */
class SheetDialog$1 extends AccessibilityDelegateCompat {
    final SheetDialog this$0;

    public SheetDialog$1(SheetDialog this$0) {
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        if (this.this$0.cancelable) {
            accessibilityNodeInfoCompat.addAction(1048576);
            accessibilityNodeInfoCompat.setDismissable(true);
        } else {
            accessibilityNodeInfoCompat.setDismissable(false);
        }
    }

    public boolean performAccessibilityAction(View view, int number, Bundle bundle) {
        if (number == 1048576) {
            SheetDialog sheetDialog = this.this$0;
            if (sheetDialog.cancelable) {
                sheetDialog.cancel();
                return true;
            }
        }

        return super.performAccessibilityAction(view, number, bundle);
    }
}
