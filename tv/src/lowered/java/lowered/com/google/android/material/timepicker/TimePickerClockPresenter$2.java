package lowered.com.google.android.material.timepicker;

/** com.google.android.material.timepicker.TimePickerClockPresenter$2 */
public final class TimePickerClockPresenter$2 {
    /** Lcom/google/android/material/timepicker/TimePickerClockPresenter; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/timepicker/TimePickerClockPresenter;Landroid/content/Context;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter$2) self).this$0 = arg1;
        ((api.com.google.android.material.timepicker.ClickActionDelegate) self).$init(arg2, arg3);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        ((api.com.google.android.material.timepicker.ClickActionDelegate) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = ((api.android.view.View) arg1).getResources();
        i0 = api.com.google.android.material.R$string.material_minute_suffix;
        o1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter$2) self).this$0;
        o1 = api.com.google.android.material.timepicker.TimePickerClockPresenter.access$000(o1);
        i1 = ((api.com.google.android.material.timepicker.TimeModel) o1).minute;
        o1 = api.java.lang.String.valueOf$2(i1);
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
        arg1 = ((api.android.content.res.Resources) arg1).getString(i0, o1);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setContentDescription(arg1);
        return;
    }
}
