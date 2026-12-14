package com.google.android.material.badge;

/** BadgeUtils.java */
class BadgeUtils$4 extends androidx.core.view.AccessibilityDelegateCompat {
    public BadgeUtils$4(android.view.View.AccessibilityDelegate accessibilityDelegate) {
        super(accessibilityDelegate);
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View view, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setContentDescription((CharSequence) null);
    }
}
