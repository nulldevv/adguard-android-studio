package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.NavigationMenuItemView$1 */
public final class NavigationMenuItemView$1 {
    /** Lcom/google/android/material/internal/NavigationMenuItemView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/internal/NavigationMenuItemView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.NavigationMenuItemView$1) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = ((api.com.google.android.material.internal.NavigationMenuItemView$1) self).this$0;
        iA1 = ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).checkable;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCheckable(iA1);
        return;
    }
}
