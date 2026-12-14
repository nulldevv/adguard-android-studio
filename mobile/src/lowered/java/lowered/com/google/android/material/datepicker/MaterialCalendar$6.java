package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.MaterialCalendar$6 */
public final class MaterialCalendar$6 {
    /** Lcom/google/android/material/datepicker/MaterialCalendar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/MaterialCalendar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialCalendar$6) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar$6) self).this$0;
                    arg1 = api.com.google.android.material.datepicker.MaterialCalendar.access$500(arg1);
                    iA1 = ((api.android.view.View) arg1).getVisibility();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar$6) self).this$0;
                    i0 = api.com.google.android.material.R$string.mtrl_picker_toggle_to_year_selection;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getString(i0);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar$6) self).this$0;
                    i0 = api.com.google.android.material.R$string.mtrl_picker_toggle_to_day_selection;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getString(i0);
                case 3:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setHintText(arg1);
                    return;
            }
        }
    }
}
