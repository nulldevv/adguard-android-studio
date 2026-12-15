package com.google.android.material.badge;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** BadgeUtils.java */
class BadgeUtils$3 extends AccessibilityDelegateCompat {
    final BadgeDrawable val$badgeDrawable;

    public BadgeUtils$3(BadgeDrawable val$badgeDrawable) {
        this.val$badgeDrawable = val$badgeDrawable;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setContentDescription(this.val$badgeDrawable.getContentDescription());
    }
}
