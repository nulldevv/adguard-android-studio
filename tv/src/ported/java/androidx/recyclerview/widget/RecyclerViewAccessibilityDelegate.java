package androidx.recyclerview.widget;

/** RecyclerViewAccessibilityDelegate.java */
public class RecyclerViewAccessibilityDelegate extends androidx.core.view.AccessibilityDelegateCompat {
    private final androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate mItemDelegate;
    final androidx.recyclerview.widget.RecyclerView mRecyclerView;

    public RecyclerViewAccessibilityDelegate(androidx.recyclerview.widget.RecyclerView recyclerView) {
        super();
        this.mRecyclerView = recyclerView;
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = this.getItemDelegate();
        if (accessibilityDelegateCompat == null) {
            androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate itemDelegate = new androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate(this);
            this.mItemDelegate = itemDelegate;
            return;
        }
        boolean flag = accessibilityDelegateCompat instanceof androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate;
        if (!flag) {
            androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate itemDelegate2 = new androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate(this);
            this.mItemDelegate = itemDelegate2;
            return;
        }
        androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate itemDelegate3 = (androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate) accessibilityDelegateCompat;
        this.mItemDelegate = itemDelegate3;
    }

    public androidx.core.view.AccessibilityDelegateCompat getItemDelegate() {
        androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate itemDelegate = this.mItemDelegate;
        return itemDelegate;
    }

    public void onInitializeAccessibilityEvent(android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        boolean flag = view instanceof androidx.recyclerview.widget.RecyclerView;
        if (!flag) {
            return;
        }
        boolean flag2 = this.shouldIgnore();
        if (flag2) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        layoutManager2.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View view, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        boolean flag = this.shouldIgnore();
        if (flag) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = this.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
        layoutManager2.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat);
    }

    public boolean performAccessibilityAction(android.view.View view, int value, android.os.Bundle bundle) {
        boolean flag = super.performAccessibilityAction(view, value, bundle);
        if (!flag) {
            boolean flag2 = this.shouldIgnore();
            if (flag2) {
                return false;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView = this.mRecyclerView;
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager == null) {
                return false;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.mRecyclerView;
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
            return layoutManager2.performAccessibilityAction(value, bundle);
        }
        return true;
    }

    public boolean shouldIgnore() {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView.hasPendingAdapterUpdates();
    }
}
