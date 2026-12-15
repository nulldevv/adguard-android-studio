package com.google.android.material.bottomsheet;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** BottomSheetDialog.java */
class BottomSheetDialog$3 extends AccessibilityDelegateCompat {
    final BottomSheetDialog this$0;

    public BottomSheetDialog$3(BottomSheetDialog this$0) {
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
            BottomSheetDialog bottomSheetDialog = this.this$0;
            if (bottomSheetDialog.cancelable) {
                bottomSheetDialog.cancel();
                return true;
            }
        }

        return super.performAccessibilityAction(view, number, bundle);
    }
}
