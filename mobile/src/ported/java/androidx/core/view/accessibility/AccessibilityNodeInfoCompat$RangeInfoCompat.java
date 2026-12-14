package androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java */
public class AccessibilityNodeInfoCompat$RangeInfoCompat {
    public static final int RANGE_TYPE_FLOAT = 1;
    public static final int RANGE_TYPE_INT = 0;
    public static final int RANGE_TYPE_PERCENT = 2;
    final Object mInfo;

    public AccessibilityNodeInfoCompat$RangeInfoCompat(int value, float value2, float value3, float value4) {
        int value5 = android.os.Build.VERSION.SDK_INT;
        if (value5 < 30) {
            android.view.accessibility.AccessibilityNodeInfo.RangeInfo rangeInfo = android.view.accessibility.AccessibilityNodeInfo.RangeInfo.obtain(value, value2, value3, value4);
            this.mInfo = rangeInfo;
            return;
        }
        Object object = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api30Impl.createRangeInfo(value, value2, value3, value4);
        this.mInfo = object;
    }

    public AccessibilityNodeInfoCompat$RangeInfoCompat(Object object) {
        this.mInfo = object;
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat obtain(int value, float value2, float value3, float value4) {
        android.view.accessibility.AccessibilityNodeInfo.RangeInfo rangeInfo = android.view.accessibility.AccessibilityNodeInfo.RangeInfo.obtain(value, value2, value3, value4);
        return new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat((Object) rangeInfo);
    }

    public float getCurrent() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.RangeInfo rangeInfo = (android.view.accessibility.AccessibilityNodeInfo.RangeInfo) object;
        return rangeInfo.getCurrent();
    }

    public float getMax() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.RangeInfo rangeInfo = (android.view.accessibility.AccessibilityNodeInfo.RangeInfo) object;
        return rangeInfo.getMax();
    }

    public float getMin() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.RangeInfo rangeInfo = (android.view.accessibility.AccessibilityNodeInfo.RangeInfo) object;
        return rangeInfo.getMin();
    }

    public int getType() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.RangeInfo rangeInfo = (android.view.accessibility.AccessibilityNodeInfo.RangeInfo) object;
        return rangeInfo.getType();
    }
}
