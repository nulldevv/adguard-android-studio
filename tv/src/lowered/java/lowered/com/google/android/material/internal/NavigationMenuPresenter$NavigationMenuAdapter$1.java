package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter$1 */
public final class NavigationMenuPresenter$NavigationMenuAdapter$1 {
    /** Lcom/google/android/material/internal/NavigationMenuPresenter$NavigationMenuAdapter; */
    public Object this$1;
    public boolean val$isHeader;
    public int val$position;

    /** <init>(Lcom/google/android/material/internal/NavigationMenuPresenter$NavigationMenuAdapter;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter$1) self).this$1 = arg1;
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter$1) self).val$position = arg2;
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter$1) self).val$isHeader = arg3;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter$1) self).this$1;
        i1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter$1) self).val$position;
        i2 = api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.access$100(o0, i1);
        i6 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter$1) self).val$isHeader;
        i7 = ((api.android.view.View) arg1).isSelected();
        i3 = 1;
        i4 = 1;
        i5 = 1;
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i2, i3, i4, i5, i6, i7);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCollectionItemInfo(arg1);
        return;
    }
}
