package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuViewAccessibilityDelegate */
public final class NavigationMenuPresenter$NavigationMenuViewAccessibilityDelegate {
    /** Lcom/google/android/material/internal/NavigationMenuPresenter; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/internal/NavigationMenuPresenter;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuViewAccessibilityDelegate) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) self).$init(arg2);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuViewAccessibilityDelegate) self).this$0;
        arg1 = ((api.com.google.android.material.internal.NavigationMenuPresenter) arg1).adapter;
        iA1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) arg1).getRowCount();
        i0 = 1;
        i1 = 0;
        o1 = null;
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(iA1, i0, i1);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCollectionInfo(arg1);
        return;
    }
}
