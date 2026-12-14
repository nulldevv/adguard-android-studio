package androidx.core.view.accessibility;

/** AccessibilityNodeProviderCompat.java */
public class AccessibilityNodeProviderCompat {
    public static final int HOST_VIEW_ID = -1;
    private final Object mProvider;

    public AccessibilityNodeProviderCompat() {
        androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi26 accessibilityNodeProviderApi26 = new androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi26(this);
        this.mProvider = accessibilityNodeProviderApi26;
    }

    public AccessibilityNodeProviderCompat(Object object) {
        this.mProvider = object;
    }

    public void addExtraDataToAccessibilityNodeInfo(int value, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String text, android.os.Bundle bundle) {

    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int value) {
        return null;
    }

    public java.util.List findAccessibilityNodeInfosByText(String text, int value) {
        return null;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat findFocus(int value) {
        return null;
    }

    public Object getProvider() {
        return this.mProvider;
    }

    public boolean performAction(int value, int value2, android.os.Bundle bundle) {
        return false;
    }
}
