package androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java */
public final class AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder {
    private int mColumnIndex;
    private int mColumnSpan;
    private String mColumnTitle;
    private boolean mHeading;
    private int mRowIndex;
    private int mRowSpan;
    private String mRowTitle;
    private boolean mSelected;

    public AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder() {}

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat build() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 33) {
            int value2 = this.mRowIndex;
            int value3 = this.mRowSpan;
            int value4 = this.mColumnIndex;
            int value5 = this.mColumnSpan;
            boolean flag = this.mHeading;
            boolean flag2 = this.mSelected;
            return androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api21Impl.createCollectionItemInfo(value2, value3, value4, value5, flag, flag2);
        }
        boolean flag3 = this.mHeading;
        int value6 = this.mColumnIndex;
        int value7 = this.mRowIndex;
        int value8 = this.mColumnSpan;
        int value9 = this.mRowSpan;
        boolean flag4 = this.mSelected;
        String text = this.mRowTitle;
        String text2 = this.mColumnTitle;
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.buildCollectionItemInfoCompat(flag3, value6, value7, value8, value9, flag4, text, text2);
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder setColumnIndex(int value) {
        this.mColumnIndex = value;
        return this;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder setColumnSpan(int value) {
        this.mColumnSpan = value;
        return this;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder setColumnTitle(String text) {
        this.mColumnTitle = text;
        return this;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder setHeading(boolean flag) {
        this.mHeading = flag;
        return this;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder setRowIndex(int value) {
        this.mRowIndex = value;
        return this;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder setRowSpan(int value) {
        this.mRowSpan = value;
        return this;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder setRowTitle(String text) {
        this.mRowTitle = text;
        return this;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat$Builder setSelected(boolean flag) {
        this.mSelected = flag;
        return this;
    }
}
