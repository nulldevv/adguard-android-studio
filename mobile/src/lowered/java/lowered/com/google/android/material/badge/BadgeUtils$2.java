package lowered.com.google.android.material.badge;

/** com.google.android.material.badge.BadgeUtils$2 */
public final class BadgeUtils$2 {
    /** Lcom/google/android/material/badge/BadgeDrawable; */
    public Object val$badgeDrawable;

    /** <init>(Landroid/view/View$AccessibilityDelegate;Lcom/google/android/material/badge/BadgeDrawable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.badge.BadgeUtils$2) self).val$badgeDrawable = arg2;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init(arg1);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = ((api.com.google.android.material.badge.BadgeUtils$2) self).val$badgeDrawable;
        arg1 = ((api.com.google.android.material.badge.BadgeDrawable) arg1).getContentDescription();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setContentDescription(arg1);
        return;
    }
}
