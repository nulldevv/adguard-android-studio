package androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java */
public final class AccessibilityNodeInfoCompat$TouchDelegateInfoCompat {
    final android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo mInfo;

    public AccessibilityNodeInfoCompat$TouchDelegateInfoCompat(android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo) {
        this.mInfo = touchDelegateInfo;
    }

    public AccessibilityNodeInfoCompat$TouchDelegateInfoCompat(java.util.Map map) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 29) {
            this.mInfo = null;
            return;
        }
        android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo = androidx.core.view.accessibility.r.a(map);
        this.mInfo = touchDelegateInfo;
    }

    public android.graphics.Region getRegionAt(int value) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 29) {
            return null;
        }
        android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo = this.mInfo;
        return androidx.core.view.accessibility.p.a(touchDelegateInfo, value);
    }

    public int getRegionCount() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 29) {
            return 0;
        }
        android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo = this.mInfo;
        return androidx.core.view.accessibility.q.a(touchDelegateInfo);
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getTargetForRegion(android.graphics.Region region) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 29) {
            return null;
        }
        android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo = androidx.core.view.accessibility.o.a(touchDelegateInfo, region);
        if (accessibilityNodeInfo == null) {
            return null;
        }
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
    }
}
