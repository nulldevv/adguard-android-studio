package com.google.android.material.badge;

import android.view.View;
import android.view.View.AccessibilityDelegate;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** BadgeUtils.java */
class BadgeUtils$2 extends AccessibilityDelegateCompat {
    final BadgeDrawable val$badgeDrawable;

    public BadgeUtils$2(AccessibilityDelegate accessibilityDelegate, BadgeDrawable val$badgeDrawable) {
        super(accessibilityDelegate);
        this.val$badgeDrawable = val$badgeDrawable;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setContentDescription(this.val$badgeDrawable.getContentDescription());
    }
}
