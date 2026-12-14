package androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java */
class AccessibilityNodeInfoCompat$Api21Impl {
    private AccessibilityNodeInfoCompat$Api21Impl() {}

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat createCollectionItemInfo(int value, int value2, int value3, int value4, boolean flag, boolean flag2) {
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.obtain(value, value2, value3, value4, flag, flag2);
        return new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat((Object) collectionItemInfo);
    }
}
