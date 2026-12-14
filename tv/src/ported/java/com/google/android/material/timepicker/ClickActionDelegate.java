package com.google.android.material.timepicker;

/** ClickActionDelegate.java */
class ClickActionDelegate extends androidx.core.view.AccessibilityDelegateCompat {
    private final androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat clickAction;

    public ClickActionDelegate(android.content.Context context, int value) {
        super();
        String text = context.getString(value);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat accessibilityActionCompat = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat(16, (CharSequence) text);
        this.clickAction = accessibilityActionCompat;
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View view, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat accessibilityActionCompat = this.clickAction;
        accessibilityNodeInfoCompat.addAction(accessibilityActionCompat);
    }
}
