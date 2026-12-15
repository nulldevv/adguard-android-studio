package lowered.com.google.android.material.timepicker;

/** ChipTextInputComboView.java (com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter) */
public final class ChipTextInputComboView$TextFormatter {
    public static final String DEFAULT_TEXT = "00";
    /** Lcom/google/android/material/timepicker/ChipTextInputComboView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/timepicker/ChipTextInputComboView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter) self).this$0 = arg1;
        ((api.com.google.android.material.internal.TextWatcherAdapter) self).$init();
        return;
    }

    /** <init>(Lcom/google/android/material/timepicker/ChipTextInputComboView;Lcom/google/android/material/timepicker/ChipTextInputComboView$1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter) self).$init(arg1);
        return;
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    o1 = "00";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter) self).this$0;
                    arg1 = api.com.google.android.material.timepicker.ChipTextInputComboView.access$200(arg1);
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter) self).this$0;
                    o0 = api.com.google.android.material.timepicker.ChipTextInputComboView.access$100(o0, o1);
                    ((api.android.widget.TextView) arg1).setText(o0);
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter) self).this$0;
                    arg1 = api.com.google.android.material.timepicker.ChipTextInputComboView.access$100(o0, arg1);
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter) self).this$0;
                    o0 = api.com.google.android.material.timepicker.ChipTextInputComboView.access$200(o0);
                    i2 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter) self).this$0;
                    arg1 = api.com.google.android.material.timepicker.ChipTextInputComboView.access$100(arg1, o1);
                case 4:
                    ((api.android.widget.TextView) o0).setText(arg1);
                    return;
            }
        }
    }
}
