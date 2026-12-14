package androidx.drawerlayout.widget;

/** DrawerLayout.java */
final class DrawerLayout$ChildAccessibilityDelegate extends androidx.core.view.AccessibilityDelegateCompat {
    public DrawerLayout$ChildAccessibilityDelegate() {
        super();
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View view, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        boolean flag = androidx.drawerlayout.widget.DrawerLayout.includeChildForAccessibility(view);
        if (flag) {
            return;
        }
        accessibilityNodeInfoCompat.setParent((android.view.View) null);
    }
}
