package androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java */
class AccessibilityNodeInfoCompat$Api30Impl {
    private AccessibilityNodeInfoCompat$Api30Impl() {}

    public static Object createRangeInfo(int value, float value2, float value3, float value4) {
        android.view.accessibility.AccessibilityNodeInfo.RangeInfo rangeInfo = new android.view.accessibility.AccessibilityNodeInfo.RangeInfo(value, value2, value3, value4);
        return rangeInfo;
    }

    public static CharSequence getStateDescription(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static void setStateDescription(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
