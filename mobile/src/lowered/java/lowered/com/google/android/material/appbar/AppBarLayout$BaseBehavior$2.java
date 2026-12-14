package lowered.com.google.android.material.appbar;

/** com.google.android.material.appbar.AppBarLayout$BaseBehavior$2 */
public final class AppBarLayout$BaseBehavior$2 {
    /** Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$2) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$2) self).this$0;
        iA1 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior.access$000(arg1);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setScrollable(iA1);
        arg1 = api.android.widget.ScrollView.class;
        arg1 = ((api.java.lang.Class) arg1).getName();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setClassName(arg1);
        return;
    }
}
