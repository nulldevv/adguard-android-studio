package lowered.com.google.android.material.datepicker;

/** SingleDateSelector.java (com.google.android.material.datepicker.SingleDateSelector$1) */
public final class SingleDateSelector$1 {
    /** Lcom/google/android/material/datepicker/SingleDateSelector; */
    public Object this$0;
    /** Lcom/google/android/material/textfield/TextInputLayout; */
    public Object val$dateTextInput;
    /** Lcom/google/android/material/datepicker/OnSelectionChangedListener; */
    public Object val$listener;

    /** <init>(Lcom/google/android/material/datepicker/SingleDateSelector;Ljava/lang/String;Ljava/text/DateFormat;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/OnSelectionChangedListener;Lcom/google/android/material/textfield/TextInputLayout;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).this$0 = arg1;
        ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).val$listener = arg6;
        ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).val$dateTextInput = arg7;
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).$init(arg2, arg3, arg4, arg5);
        return;
    }

    /** onInvalidDate()V */
    public static void onInvalidDate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).this$0;
        o1 = ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).val$dateTextInput;
        o1 = ((api.com.google.android.material.textfield.TextInputLayout) o1).getError();
        api.com.google.android.material.datepicker.SingleDateSelector.access$102(o0, o1);
        o0 = ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).val$listener;
        ((api.com.google.android.material.datepicker.OnSelectionChangedListener) o0).onIncompleteSelectionChanged();
        return;
    }

    /** onValidDate(Ljava/lang/Long;)V */
    public static void onValidDate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).this$0;
                    api.com.google.android.material.datepicker.SingleDateSelector.access$000(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).this$0;
                    l1 = ((api.java.lang.Long) arg1).longValue();
                    ((api.com.google.android.material.datepicker.SingleDateSelector) o0).select(l1);
                case 3:
                    arg1 = ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).this$0;
                    i0 = 0;
                    o0 = null;
                    api.com.google.android.material.datepicker.SingleDateSelector.access$102(arg1, o0);
                    arg1 = ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).val$listener;
                    o0 = ((api.com.google.android.material.datepicker.SingleDateSelector$1) self).this$0;
                    o0 = ((api.com.google.android.material.datepicker.SingleDateSelector) o0).getSelection();
                    ((api.com.google.android.material.datepicker.OnSelectionChangedListener) arg1).onSelectionChanged(o0);
                    return;
            }
        }
    }
}
