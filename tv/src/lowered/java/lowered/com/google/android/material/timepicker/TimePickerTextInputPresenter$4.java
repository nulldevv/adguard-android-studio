package lowered.com.google.android.material.timepicker;

/** com.google.android.material.timepicker.TimePickerTextInputPresenter$4 */
public final class TimePickerTextInputPresenter$4 {
    /** Lcom/google/android/material/timepicker/TimePickerTextInputPresenter; */
    public Object this$0;
    /** Lcom/google/android/material/timepicker/TimeModel; */
    public Object val$time;

    /** <init>(Lcom/google/android/material/timepicker/TimePickerTextInputPresenter;Landroid/content/Context;ILcom/google/android/material/timepicker/TimeModel;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$4) self).this$0 = arg1;
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$4) self).val$time = arg4;
        ((api.com.google.android.material.timepicker.ClickActionDelegate) self).$init(arg2, arg3);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.com.google.android.material.timepicker.ClickActionDelegate) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = ((api.android.view.View) arg1).getResources();
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$4) self).val$time;
        i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).getHourContentDescriptionResId();
        o1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$4) self).val$time;
        i1 = ((api.com.google.android.material.timepicker.TimeModel) o1).getHourForDisplay();
        o1 = api.java.lang.String.valueOf$2(i1);
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
        arg1 = ((api.android.content.res.Resources) arg1).getString(i0, o1);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setContentDescription(arg1);
        return;
    }
}
