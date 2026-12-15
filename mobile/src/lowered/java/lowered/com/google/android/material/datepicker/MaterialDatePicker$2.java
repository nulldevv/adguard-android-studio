package lowered.com.google.android.material.datepicker;

/** MaterialDatePicker.java (com.google.android.material.datepicker.MaterialDatePicker$2) */
public final class MaterialDatePicker$2 {
    /** Lcom/google/android/material/datepicker/MaterialDatePicker; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/MaterialDatePicker;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialDatePicker$2) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg1).$init();
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker$2) self).this$0;
        o0 = api.com.google.android.material.datepicker.MaterialDatePicker.access$100(o0);
        o0 = ((api.com.google.android.material.datepicker.DateSelector) o0).getError();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = ", ";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getText();
        ((api.java.lang.StringBuilder) arg1).append$2(o0);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setContentDescription(arg1);
        return;
    }
}
