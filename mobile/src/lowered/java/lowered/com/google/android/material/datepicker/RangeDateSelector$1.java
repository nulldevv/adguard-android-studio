package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.RangeDateSelector$1 */
public final class RangeDateSelector$1 {
    /** Lcom/google/android/material/datepicker/RangeDateSelector; */
    public Object this$0;
    /** Lcom/google/android/material/textfield/TextInputLayout; */
    public Object val$endTextInput;
    /** Lcom/google/android/material/datepicker/OnSelectionChangedListener; */
    public Object val$listener;
    /** Lcom/google/android/material/textfield/TextInputLayout; */
    public Object val$startTextInput;

    /** <init>(Lcom/google/android/material/datepicker/RangeDateSelector;Ljava/lang/String;Ljava/text/DateFormat;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/datepicker/OnSelectionChangedListener;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).this$0 = arg1;
        ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).val$startTextInput = arg6;
        ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).val$endTextInput = arg7;
        ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).val$listener = arg8;
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).$init(arg2, arg3, arg4, arg5);
        return;
    }

    /** onInvalidDate()V */
    public static void onInvalidDate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).this$0;
        i1 = 0;
        o1 = null;
        api.com.google.android.material.datepicker.RangeDateSelector.access$002(o0, o1);
        o0 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).this$0;
        o1 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).val$startTextInput;
        o2 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).val$endTextInput;
        o3 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).val$listener;
        api.com.google.android.material.datepicker.RangeDateSelector.access$100(o0, o1, o2, o3);
        return;
    }

    /** onValidDate(Ljava/lang/Long;)V */
    public static void onValidDate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).this$0;
        api.com.google.android.material.datepicker.RangeDateSelector.access$002(o0, arg1);
        arg1 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).this$0;
        o0 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).val$startTextInput;
        o1 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).val$endTextInput;
        o2 = ((api.com.google.android.material.datepicker.RangeDateSelector$1) self).val$listener;
        api.com.google.android.material.datepicker.RangeDateSelector.access$100(arg1, o0, o1, o2);
        return;
    }
}
