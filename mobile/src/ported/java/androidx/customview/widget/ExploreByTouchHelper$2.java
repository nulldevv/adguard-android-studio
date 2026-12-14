package androidx.customview.widget;

/** ExploreByTouchHelper.java */
class ExploreByTouchHelper$2 implements androidx.customview.widget.FocusStrategy$CollectionAdapter {
    public ExploreByTouchHelper$2() {}

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat get(androidx.collection.SparseArrayCompat sparseArrayCompat, int value) {
        Object object = sparseArrayCompat.valueAt(value);
        return (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) object;
    }

    public Object get(Object object, int value) {
        androidx.collection.SparseArrayCompat sparseArrayCompat = (androidx.collection.SparseArrayCompat) object;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = this.get(sparseArrayCompat, value);
        return accessibilityNodeInfoCompat;
    }

    public int size(androidx.collection.SparseArrayCompat sparseArrayCompat) {
        return sparseArrayCompat.size();
    }

    public int size(Object object) {
        androidx.collection.SparseArrayCompat sparseArrayCompat = (androidx.collection.SparseArrayCompat) object;
        return this.size(sparseArrayCompat);
    }
}
