package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.MaterialCalendarGridView$1 */
public final class MaterialCalendarGridView$1 {
    /** Lcom/google/android/material/datepicker/MaterialCalendarGridView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialCalendarGridView$1) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCollectionInfo(arg1);
        return;
    }
}
