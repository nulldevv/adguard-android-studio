package androidx.recyclerview.widget;

/** RecyclerViewAccessibilityDelegate.java */
public class RecyclerViewAccessibilityDelegate$ItemDelegate extends androidx.core.view.AccessibilityDelegateCompat {
    private java.util.Map mOriginalItemDelegates;
    final androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate mRecyclerViewDelegate;

    public RecyclerViewAccessibilityDelegate$ItemDelegate(androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate) {
        super();
        java.util.WeakHashMap weakHashMap = new java.util.WeakHashMap();
        this.mOriginalItemDelegates = weakHashMap;
        this.mRecyclerViewDelegate = recyclerViewAccessibilityDelegate;
    }

    public boolean dispatchPopulateAccessibilityEvent(android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.get((Object) view);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = (androidx.core.view.AccessibilityDelegateCompat) object;
        if (accessibilityDelegateCompat == null) {
            return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        return accessibilityDelegateCompat.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public androidx.core.view.accessibility.AccessibilityNodeProviderCompat getAccessibilityNodeProvider(android.view.View view) {
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.get((Object) view);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = (androidx.core.view.AccessibilityDelegateCompat) object;
        if (accessibilityDelegateCompat == null) {
            return super.getAccessibilityNodeProvider(view);
        }
        return accessibilityDelegateCompat.getAccessibilityNodeProvider(view);
    }

    public androidx.core.view.AccessibilityDelegateCompat getAndRemoveOriginalDelegateForItem(android.view.View view) {
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.remove((Object) view);
        return (androidx.core.view.AccessibilityDelegateCompat) object;
    }

    public void onInitializeAccessibilityEvent(android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.get((Object) view);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = (androidx.core.view.AccessibilityDelegateCompat) object;
        if (accessibilityDelegateCompat == null) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            return;
        }
        accessibilityDelegateCompat.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View view, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = this.mRecyclerViewDelegate;
        boolean flag = recyclerViewAccessibilityDelegate.shouldIgnore();
        if (flag) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            return;
        }
        androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate2 = this.mRecyclerViewDelegate;
        androidx.recyclerview.widget.RecyclerView recyclerView = recyclerViewAccessibilityDelegate2.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            return;
        }
        androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate3 = this.mRecyclerViewDelegate;
        androidx.recyclerview.widget.RecyclerView recyclerView2 = recyclerViewAccessibilityDelegate3.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
        layoutManager2.onInitializeAccessibilityNodeInfoForItem(view, accessibilityNodeInfoCompat);
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.get((Object) view);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = (androidx.core.view.AccessibilityDelegateCompat) object;
        if (accessibilityDelegateCompat == null) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            return;
        }
        accessibilityDelegateCompat.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
    }

    public void onPopulateAccessibilityEvent(android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.get((Object) view);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = (androidx.core.view.AccessibilityDelegateCompat) object;
        if (accessibilityDelegateCompat == null) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            return;
        }
        accessibilityDelegateCompat.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean onRequestSendAccessibilityEvent(android.view.ViewGroup viewGroup, android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.get((Object) viewGroup);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = (androidx.core.view.AccessibilityDelegateCompat) object;
        if (accessibilityDelegateCompat == null) {
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
        return accessibilityDelegateCompat.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean performAccessibilityAction(android.view.View view, int value, android.os.Bundle bundle) {
        androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = this.mRecyclerViewDelegate;
        boolean flag = recyclerViewAccessibilityDelegate.shouldIgnore();
        if (flag) {
            return super.performAccessibilityAction(view, value, bundle);
        }
        androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate2 = this.mRecyclerViewDelegate;
        androidx.recyclerview.widget.RecyclerView recyclerView = recyclerViewAccessibilityDelegate2.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return super.performAccessibilityAction(view, value, bundle);
        }
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.get((Object) view);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = (androidx.core.view.AccessibilityDelegateCompat) object;
        if (accessibilityDelegateCompat == null) {
            boolean flag2 = super.performAccessibilityAction(view, value, bundle);
            if (!flag2) {
                androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate3 = this.mRecyclerViewDelegate;
                androidx.recyclerview.widget.RecyclerView recyclerView2 = recyclerViewAccessibilityDelegate3.mRecyclerView;
                androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
                return layoutManager2.performAccessibilityActionForItem(view, value, bundle);
            }
            return true;
        }
        boolean flag3 = accessibilityDelegateCompat.performAccessibilityAction(view, value, bundle);
        if (!flag3) {
            androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate4 = this.mRecyclerViewDelegate;
            androidx.recyclerview.widget.RecyclerView recyclerView3 = recyclerViewAccessibilityDelegate4.mRecyclerView;
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager3 = recyclerView3.getLayoutManager();
            return layoutManager3.performAccessibilityActionForItem(view, value, bundle);
        }
        return true;
    }

    public void saveOriginalDelegate(android.view.View view) {
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = androidx.core.view.ViewCompat.getAccessibilityDelegate(view);
        if (accessibilityDelegateCompat == null) {
            return;
        }
        if (accessibilityDelegateCompat == this) {
            return;
        }
        java.util.Map map = this.mOriginalItemDelegates;
        map.put((Object) view, (Object) accessibilityDelegateCompat);
    }

    public void sendAccessibilityEvent(android.view.View view, int value) {
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.get((Object) view);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = (androidx.core.view.AccessibilityDelegateCompat) object;
        if (accessibilityDelegateCompat == null) {
            super.sendAccessibilityEvent(view, value);
            return;
        }
        accessibilityDelegateCompat.sendAccessibilityEvent(view, value);
    }

    public void sendAccessibilityEventUnchecked(android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        java.util.Map map = this.mOriginalItemDelegates;
        Object object = map.get((Object) view);
        androidx.core.view.AccessibilityDelegateCompat accessibilityDelegateCompat = (androidx.core.view.AccessibilityDelegateCompat) object;
        if (accessibilityDelegateCompat == null) {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            return;
        }
        accessibilityDelegateCompat.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
