package androidx.preference;

/** PreferenceRecyclerViewAccessibilityDelegate.java */
public class PreferenceRecyclerViewAccessibilityDelegate extends androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate {
    final androidx.core.view.AccessibilityDelegateCompat mDefaultItemDelegate;
    final androidx.core.view.AccessibilityDelegateCompat mItemDelegate;
    final androidx.recyclerview.widget.RecyclerView mRecyclerView;

    public PreferenceRecyclerViewAccessibilityDelegate(androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(recyclerView);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = super.getItemDelegate();
        this.mDefaultItemDelegate = accessibilityDelegateCompat;
        androidx.preference.PreferenceRecyclerViewAccessibilityDelegate$1 item = new androidx.preference.PreferenceRecyclerViewAccessibilityDelegate$1(this);
        this.mItemDelegate = item;
        this.mRecyclerView = recyclerView;
    }

    public androidx.core.view.AccessibilityDelegateCompat getItemDelegate() {
        return this.mItemDelegate;
    }
}
