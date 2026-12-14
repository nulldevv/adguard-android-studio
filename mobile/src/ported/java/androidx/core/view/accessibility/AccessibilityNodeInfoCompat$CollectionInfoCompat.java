package androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java */
public class AccessibilityNodeInfoCompat$CollectionInfoCompat {
    public static final int SELECTION_MODE_MULTIPLE = 2;
    public static final int SELECTION_MODE_NONE = 0;
    public static final int SELECTION_MODE_SINGLE = 1;
    final Object mInfo;

    public AccessibilityNodeInfoCompat$CollectionInfoCompat(Object object) {
        this.mInfo = object;
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat obtain(int value, int value2, boolean flag) {
        android.view.accessibility.AccessibilityNodeInfo.CollectionInfo collectionInfo = android.view.accessibility.AccessibilityNodeInfo.CollectionInfo.obtain(value, value2, flag);
        return new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat((Object) collectionInfo);
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat obtain(int value, int value2, boolean flag, int value3) {
        android.view.accessibility.AccessibilityNodeInfo.CollectionInfo collectionInfo = android.view.accessibility.AccessibilityNodeInfo.CollectionInfo.obtain(value, value2, flag, value3);
        return new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat((Object) collectionInfo);
    }

    public int getColumnCount() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionInfo collectionInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionInfo) object;
        return collectionInfo.getColumnCount();
    }

    public int getRowCount() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionInfo collectionInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionInfo) object;
        return collectionInfo.getRowCount();
    }

    public int getSelectionMode() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionInfo collectionInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionInfo) object;
        return collectionInfo.getSelectionMode();
    }

    public boolean isHierarchical() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionInfo collectionInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionInfo) object;
        return collectionInfo.isHierarchical();
    }
}
