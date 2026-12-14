package androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java */
public class AccessibilityNodeInfoCompat$CollectionItemInfoCompat {
    final Object mInfo;

    public AccessibilityNodeInfoCompat$CollectionItemInfoCompat(Object object) {
        this.mInfo = object;
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat obtain(int value, int value2, int value3, int value4, boolean flag) {
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.obtain(value, value2, value3, value4, flag);
        return new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat((Object) collectionItemInfo);
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat obtain(int value, int value2, int value3, int value4, boolean flag, boolean flag2) {
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.obtain(value, value2, value3, value4, flag, flag2);
        return new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat((Object) collectionItemInfo);
    }

    public int getColumnIndex() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo) object;
        return collectionItemInfo.getColumnIndex();
    }

    public int getColumnSpan() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo) object;
        return collectionItemInfo.getColumnSpan();
    }

    public String getColumnTitle() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 33) {
            return null;
        }
        Object object = this.mInfo;
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.getCollectionItemColumnTitle(object);
    }

    public int getRowIndex() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo) object;
        return collectionItemInfo.getRowIndex();
    }

    public int getRowSpan() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo) object;
        return collectionItemInfo.getRowSpan();
    }

    public String getRowTitle() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 33) {
            return null;
        }
        Object object = this.mInfo;
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.getCollectionItemRowTitle(object);
    }

    public boolean isHeading() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo) object;
        return collectionItemInfo.isHeading();
    }

    public boolean isSelected() {
        Object object = this.mInfo;
        android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = (android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo) object;
        return collectionItemInfo.isSelected();
    }
}
