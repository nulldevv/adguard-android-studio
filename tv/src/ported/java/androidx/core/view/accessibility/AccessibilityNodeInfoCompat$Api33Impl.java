package androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java */
class AccessibilityNodeInfoCompat$Api33Impl {
    private AccessibilityNodeInfoCompat$Api33Impl() {}

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat buildCollectionItemInfoCompat(boolean flag, int value, int value2, int value3, int value4, boolean flag2, String text, String text2) {
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder builder = new android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder();
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder builder2 = builder.setHeading(flag);
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder builder3 = builder2.setColumnIndex(value);
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder builder4 = builder3.setRowIndex(value2);
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder builder5 = builder4.setColumnSpan(value3);
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder builder6 = builder5.setRowSpan(value4);
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder builder7 = builder6.setSelected(flag2);
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder builder8 = builder7.setRowTitle(text);
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder builder9 = builder8.setColumnTitle(text2);
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = builder9.build();
        return new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat((Object) collectionItemInfo);
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat getChild(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, int value, int value2) {
        android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo.getChild(value, value2);
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance((Object) accessibilityNodeInfo2);
    }

    public static String getCollectionItemColumnTitle(Object object) {
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo) object;
        return collectionItemInfo.getColumnTitle();
    }

    public static String getCollectionItemRowTitle(Object object) {
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo) object;
        return collectionItemInfo.getRowTitle();
    }

    public static android.view.accessibility.AccessibilityNodeInfo.ExtraRenderingInfo getExtraRenderingInfo(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtraRenderingInfo();
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat getParent(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, int value) {
        android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo.getParent(value);
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance((Object) accessibilityNodeInfo2);
    }

    public static String getUniqueId(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean isTextSelectable(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static void setTextSelectable(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, boolean flag) {
        accessibilityNodeInfo.setTextSelectable(flag);
    }

    public static void setUniqueId(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, String text) {
        accessibilityNodeInfo.setUniqueId(text);
    }
}
