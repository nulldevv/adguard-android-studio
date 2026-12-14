package androidx.core.view.accessibility;

/** AccessibilityNodeProviderCompat.java */
class AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi26 extends androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19 {
    public AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi26(androidx.core.view.accessibility.AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
        super(accessibilityNodeProviderCompat);
    }

    public void addExtraDataToAccessibilityNodeInfo(int value, android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, String text, android.os.Bundle bundle) {
        androidx.core.view.accessibility.AccessibilityNodeProviderCompat accessibilityNodeProviderCompat = this.mCompat;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        accessibilityNodeProviderCompat.addExtraDataToAccessibilityNodeInfo(value, accessibilityNodeInfoCompat, text, bundle);
    }
}
