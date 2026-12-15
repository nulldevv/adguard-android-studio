package lowered.com.google.android.material.timepicker;

/** TimePickerTextInputPresenter.java (com.google.android.material.timepicker.TimePickerTextInputPresenter$1) */
public final class TimePickerTextInputPresenter$1 {
    /** Lcom/google/android/material/timepicker/TimePickerTextInputPresenter; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/timepicker/TimePickerTextInputPresenter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$1) self).this$0 = arg1;
        ((api.com.google.android.material.internal.TextWatcherAdapter) self).$init();
        return;
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = api.android.text.TextUtils.isEmpty(arg1);
                        if (i0 == 0) { block = 2; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        arg1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$1) self).this$0;
                        arg1 = api.com.google.android.material.timepicker.TimePickerTextInputPresenter.access$000(arg1);
                        i0 = 0;
                        o0 = null;
                        ((api.com.google.android.material.timepicker.TimeModel) arg1).setMinute(i0);
                        return;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.java.lang.Object) arg1).$toString();
                        iA1 = api.java.lang.Integer.parseInt(arg1);
                        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$1) self).this$0;
                        o0 = api.com.google.android.material.timepicker.TimePickerTextInputPresenter.access$000(o0);
                        ((api.com.google.android.material.timepicker.TimeModel) o0).setMinute(iA1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return;
            }
        }
    }
}
