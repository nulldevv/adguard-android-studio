package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.DateFormatTextWatcher */
public abstract class DateFormatTextWatcher {
    public static final int VALIDATION_DELAY = 1000;
    /** Lcom/google/android/material/datepicker/CalendarConstraints; */
    public Object constraints;
    /** Ljava/text/DateFormat; */
    public Object dateFormat;
    public String outOfRange;
    /** Ljava/lang/Runnable; */
    public Object setErrorCallback;
    /** Ljava/lang/Runnable; */
    public Object setRangeErrorCallback;
    /** Lcom/google/android/material/textfield/TextInputLayout; */
    public Object textInputLayout;

    /** onValidDate(Ljava/lang/Long;)V */
    public abstract void onValidDate(Object arg1);

    /** <init>(Ljava/lang/String;Ljava/text/DateFormat;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/datepicker/CalendarConstraints;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA3 = 0;
        ((api.com.google.android.material.internal.TextWatcherAdapter) self).$init();
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).dateFormat = arg2;
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).textInputLayout = arg3;
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).constraints = arg4;
        arg2 = ((api.android.view.View) arg3).getContext();
        iA3 = api.com.google.android.material.R$string.mtrl_picker_out_of_range;
        arg2 = ((api.android.content.Context) arg2).getString(iA3);
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).outOfRange = arg2;
        arg2 = api.com.google.android.material.datepicker.a.$allocate();
        ((api.com.google.android.material.datepicker.a) arg2).$init(self, arg1);
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).setErrorCallback = arg2;
        return;
    }

    /** a(Lcom/google/android/material/datepicker/DateFormatTextWatcher;J)V */
    public static void a(Object arg1, long arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) arg1).lambda$createRangeErrorCallback$1(arg2);
        return;
    }

    /** b(Lcom/google/android/material/datepicker/DateFormatTextWatcher;Ljava/lang/String;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) arg1).lambda$new$0(arg2);
        return;
    }

    /** createRangeErrorCallback(J)Ljava/lang/Runnable; */
    public static Object createRangeErrorCallback(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.datepicker.b.$allocate();
        ((api.com.google.android.material.datepicker.b) o0).$init(self, arg1);
        return o0;
    }

    /** lambda$createRangeErrorCallback$1(J)V */
    public static void lambda$createRangeErrorCallback$1(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        oA1 = api.com.google.android.material.datepicker.DateStrings.getDateString(arg1);
        oA2 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).textInputLayout;
        o0 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).outOfRange;
        oA1 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).sanitizeDateString(oA1);
        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
        oA1 = api.java.lang.String.format(o0, oA1);
        ((api.com.google.android.material.textfield.TextInputLayout) oA2).setError(oA1);
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).onInvalidDate();
        return;
    }

    /** lambda$new$0(Ljava/lang/String;)V */
    public static void lambda$new$0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        long l5 = 0L;
        o0 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).textInputLayout;
        o1 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).dateFormat;
        o2 = ((api.android.view.View) o0).getContext();
        i3 = api.com.google.android.material.R$string.mtrl_picker_invalid_format;
        o3 = ((api.android.content.Context) o2).getString(i3);
        i4 = api.com.google.android.material.R$string.mtrl_picker_invalid_format_use;
        o4 = ((api.android.content.Context) o2).getString(i4);
        arg1 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).sanitizeDateString(arg1);
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        arg1 = api.java.lang.String.format(o4, arg1);
        i4 = api.com.google.android.material.R$string.mtrl_picker_invalid_format_example;
        o2 = ((api.android.content.Context) o2).getString(i4);
        o4 = api.java.util.Date.$allocate();
        o5 = api.com.google.android.material.datepicker.UtcDates.getTodayCalendar();
        l5 = ((api.java.util.Calendar) o5).getTimeInMillis();
        ((api.java.util.Date) o4).$init(l5);
        o1 = ((api.java.text.DateFormat) o1).format(o4);
        o1 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).sanitizeDateString(o1);
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
        o1 = api.java.lang.String.format(o2, o1);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        ((api.java.lang.StringBuilder) o2).append(o3);
        o3 = "\n";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(arg1);
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.com.google.android.material.textfield.TextInputLayout) o0).setError(arg1);
        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).onInvalidDate();
        return;
    }

    /** sanitizeDateString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object sanitizeDateString(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 32;
        i1 = 160;
        arg1 = ((api.java.lang.String) arg1).replace(i0, i1);
        return arg1;
    }

    /** onInvalidDate()V */
    public static void onInvalidDate(Object self) throws Throwable {
        return;
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA2 = null, oA3 = null, oA4 = null;
        long lA1 = 0L, lA2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).textInputLayout;
                    oA3 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).setErrorCallback;
                    ((api.android.view.View) oA2).removeCallbacks(oA3);
                    oA2 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).textInputLayout;
                    oA3 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).setRangeErrorCallback;
                    ((api.android.view.View) oA2).removeCallbacks(oA3);
                    oA2 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).textInputLayout;
                    arg3 = 0;
                    oA3 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) oA2).setError(oA3);
                    ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).onValidDate(oA3);
                    arg2 = api.android.text.TextUtils.isEmpty(arg1);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        oA2 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).dateFormat;
                        arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                        arg1 = ((api.java.text.DateFormat) oA2).parse(arg1);
                        oA2 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).textInputLayout;
                        ((api.com.google.android.material.textfield.TextInputLayout) oA2).setError(oA3);
                        lA2 = ((api.java.util.Date) arg1).getTime();
                        oA4 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).constraints;
                        oA4 = ((api.com.google.android.material.datepicker.CalendarConstraints) oA4).getDateValidator();
                        arg4 = ((api.com.google.android.material.datepicker.CalendarConstraints$DateValidator) oA4).isValid(lA2);
                        if (arg4 == 0) { block = 5; continue; }
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        oA4 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).constraints;
                        arg4 = ((api.com.google.android.material.datepicker.CalendarConstraints) oA4).isWithinBounds(lA2);
                        if (arg4 == 0) { block = 5; continue; }
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        lA1 = ((api.java.util.Date) arg1).getTime();
                        arg1 = api.java.lang.Long.valueOf(lA1);
                        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).onValidDate(arg1);
                        return;
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).createRangeErrorCallback(lA2);
                        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).setRangeErrorCallback = arg1;
                        oA2 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).textInputLayout;
                        ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).runValidation(oA2, arg1);
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).textInputLayout;
                    oA2 = ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).setErrorCallback;
                    ((api.com.google.android.material.datepicker.DateFormatTextWatcher) self).runValidation(arg1, oA2);
                case 8:
                    return;
            }
        }
    }

    /** runValidation(Landroid/view/View;Ljava/lang/Runnable;)V */
    public static void runValidation(Object self, Object arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        l0 = 1000L;
        ((api.android.view.View) arg1).postDelayed(arg2, l0);
        return;
    }
}
