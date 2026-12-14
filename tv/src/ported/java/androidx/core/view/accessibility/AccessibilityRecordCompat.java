package androidx.core.view.accessibility;

/** AccessibilityRecordCompat.java */
public class AccessibilityRecordCompat {
    private final android.view.accessibility.AccessibilityRecord mRecord;

    public AccessibilityRecordCompat(Object object) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = (android.view.accessibility.AccessibilityRecord) object;
        this.mRecord = accessibilityRecord;
    }

    public static int getMaxScrollX(android.view.accessibility.AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollX();
    }

    public static int getMaxScrollY(android.view.accessibility.AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollY();
    }

    public static androidx.core.view.accessibility.AccessibilityRecordCompat obtain() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = android.view.accessibility.AccessibilityRecord.obtain();
        return new androidx.core.view.accessibility.AccessibilityRecordCompat((Object) accessibilityRecord);
    }

    public static androidx.core.view.accessibility.AccessibilityRecordCompat obtain(androidx.core.view.accessibility.AccessibilityRecordCompat accessibilityRecordCompat) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = accessibilityRecordCompat.mRecord;
        android.view.accessibility.AccessibilityRecord accessibilityRecord2 = android.view.accessibility.AccessibilityRecord.obtain(accessibilityRecord);
        return new androidx.core.view.accessibility.AccessibilityRecordCompat((Object) accessibilityRecord2);
    }

    public static void setMaxScrollX(android.view.accessibility.AccessibilityRecord accessibilityRecord, int value) {
        accessibilityRecord.setMaxScrollX(value);
    }

    public static void setMaxScrollY(android.view.accessibility.AccessibilityRecord accessibilityRecord, int value) {
        accessibilityRecord.setMaxScrollY(value);
    }

    public static void setSource(android.view.accessibility.AccessibilityRecord accessibilityRecord, android.view.View view, int value) {
        accessibilityRecord.setSource(view, value);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.core.view.accessibility.AccessibilityRecordCompat;
            if (flag) {
                androidx.core.view.accessibility.AccessibilityRecordCompat accessibilityRecordCompat = (androidx.core.view.accessibility.AccessibilityRecordCompat) object;
                android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
                if (accessibilityRecord != null) {
                    android.view.accessibility.AccessibilityRecord accessibilityRecord2 = accessibilityRecordCompat.mRecord;
                    return accessibilityRecord.equals((Object) accessibilityRecord2);
                }
                android.view.accessibility.AccessibilityRecord accessibilityRecord3 = accessibilityRecordCompat.mRecord;
                if (accessibilityRecord3 != null) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int getAddedCount() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getAddedCount();
    }

    public CharSequence getBeforeText() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getBeforeText();
    }

    public CharSequence getClassName() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getClassName();
    }

    public CharSequence getContentDescription() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getContentDescription();
    }

    public int getCurrentItemIndex() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getCurrentItemIndex();
    }

    public int getFromIndex() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getFromIndex();
    }

    public Object getImpl() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord;
    }

    public int getItemCount() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getItemCount();
    }

    public int getMaxScrollX() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return androidx.core.view.accessibility.AccessibilityRecordCompat.getMaxScrollX(accessibilityRecord);
    }

    public int getMaxScrollY() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return androidx.core.view.accessibility.AccessibilityRecordCompat.getMaxScrollY(accessibilityRecord);
    }

    public android.os.Parcelable getParcelableData() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getParcelableData();
    }

    public int getRemovedCount() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getRemovedCount();
    }

    public int getScrollX() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getScrollX();
    }

    public int getScrollY() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getScrollY();
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getSource() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo = accessibilityRecord.getSource();
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance((Object) accessibilityNodeInfo);
    }

    public java.util.List getText() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getText();
    }

    public int getToIndex() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getToIndex();
    }

    public int getWindowId() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.getWindowId();
    }

    public int hashCode() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        if (accessibilityRecord != null) {
            return accessibilityRecord.hashCode();
        }
        return 0;
    }

    public boolean isChecked() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.isChecked();
    }

    public boolean isEnabled() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.isEnabled();
    }

    public boolean isFullScreen() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.isFullScreen();
    }

    public boolean isPassword() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.isPassword();
    }

    public boolean isScrollable() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        return accessibilityRecord.isScrollable();
    }

    public void recycle() {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.recycle();
    }

    public void setAddedCount(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setAddedCount(value);
    }

    public void setBeforeText(CharSequence charSequence) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setBeforeText(charSequence);
    }

    public void setChecked(boolean flag) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setChecked(flag);
    }

    public void setClassName(CharSequence charSequence) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setClassName(charSequence);
    }

    public void setContentDescription(CharSequence charSequence) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setContentDescription(charSequence);
    }

    public void setCurrentItemIndex(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setCurrentItemIndex(value);
    }

    public void setEnabled(boolean flag) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setEnabled(flag);
    }

    public void setFromIndex(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setFromIndex(value);
    }

    public void setFullScreen(boolean flag) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setFullScreen(flag);
    }

    public void setItemCount(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setItemCount(value);
    }

    public void setMaxScrollX(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        androidx.core.view.accessibility.AccessibilityRecordCompat.setMaxScrollX(accessibilityRecord, value);
    }

    public void setMaxScrollY(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        androidx.core.view.accessibility.AccessibilityRecordCompat.setMaxScrollY(accessibilityRecord, value);
    }

    public void setParcelableData(android.os.Parcelable parcelable) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setParcelableData(parcelable);
    }

    public void setPassword(boolean flag) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setPassword(flag);
    }

    public void setRemovedCount(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setRemovedCount(value);
    }

    public void setScrollX(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setScrollX(value);
    }

    public void setScrollY(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setScrollY(value);
    }

    public void setScrollable(boolean flag) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setScrollable(flag);
    }

    public void setSource(android.view.View view) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setSource(view);
    }

    public void setSource(android.view.View view, int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        androidx.core.view.accessibility.AccessibilityRecordCompat.setSource(accessibilityRecord, view, value);
    }

    public void setToIndex(int value) {
        android.view.accessibility.AccessibilityRecord accessibilityRecord = this.mRecord;
        accessibilityRecord.setToIndex(value);
    }
}
