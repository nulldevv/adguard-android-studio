package lowered.com.google.android.material.datepicker;

/** SingleDateSelector.java (com.google.android.material.datepicker.SingleDateSelector) */
public final class SingleDateSelector {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Ljava/lang/CharSequence; */
    public Object error;
    /** Ljava/lang/Long; */
    public Object selectedItem;
    /** Ljava/text/SimpleDateFormat; */
    public Object textInputFormat;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.datepicker.SingleDateSelector$2.$allocate();
        ((api.com.google.android.material.datepicker.SingleDateSelector$2) o0).$init();
        api.com.google.android.material.datepicker.SingleDateSelector.CREATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$000(Lcom/google/android/material/datepicker/SingleDateSelector;)V */
    public static void access$000(Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.SingleDateSelector) arg1).clearSelection();
        return;
    }

    /** access$102(Lcom/google/android/material/datepicker/SingleDateSelector;Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object access$102(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.SingleDateSelector) arg1).error = arg2;
        return arg2;
    }

    /** access$202(Lcom/google/android/material/datepicker/SingleDateSelector;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object access$202(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.SingleDateSelector) arg1).selectedItem = arg2;
        return arg2;
    }

    /** clearSelection()V */
    public static void clearSelection(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem = o0;
        return;
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getDefaultThemeResId(Landroid/content/Context;)I */
    public static int getDefaultThemeResId(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        i0 = api.com.google.android.material.R$attr.materialCalendarTheme;
        o1 = api.com.google.android.material.datepicker.MaterialDatePicker.class;
        o1 = ((api.java.lang.Class) o1).getCanonicalName();
        iA1 = api.com.google.android.material.resources.MaterialAttributes.resolveOrThrow(arg1, i0, o1);
        return iA1;
    }

    /** getDefaultTitleResId()I */
    public static int getDefaultTitleResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$string.mtrl_picker_date_header_title;
        return i0;
    }

    /** getError()Ljava/lang/String; */
    public static Object getError(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).error;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).error;
                    o0 = ((api.java.lang.CharSequence) o0).$toString();
                case 3:
                    return o0;
            }
        }
    }

    /** getSelectedDays()Ljava/util/Collection; */
    public static Object getSelectedDays(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).add(o1);
                case 2:
                    return o0;
            }
        }
    }

    /** getSelectedRanges()Ljava/util/Collection; */
    public static Object getSelectedRanges(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        return o0;
    }

    /** getSelection()Ljava/lang/Long; */
    public static Object getSelection(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem;
        return o0;
    }

    /** getSelection()Ljava/lang/Object; */
    public static Object getSelection$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).getSelection();
        return o0;
    }

    /** getSelectionContentDescription(Landroid/content/Context;)Ljava/lang/String; */
    public static Object getSelectionContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o0 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$string.mtrl_picker_announce_current_selection_none;
                    o0 = ((api.android.content.res.Resources) arg1).getString(i0);
                    block = 3; continue;
                case 2:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    o0 = api.com.google.android.material.datepicker.DateStrings.getYearMonthDay(l0);
                case 3:
                    i1 = api.com.google.android.material.R$string.mtrl_picker_announce_current_selection;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i1, o0);
                    return arg1;
            }
        }
    }

    /** getSelectionDisplayString(Landroid/content/Context;)Ljava/lang/String; */
    public static Object getSelectionDisplayString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o0 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$string.mtrl_picker_date_header_unselected;
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i0);
                    return arg1;
                case 2:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    o0 = api.com.google.android.material.datepicker.DateStrings.getYearMonthDay(l0);
                    i1 = api.com.google.android.material.R$string.mtrl_picker_date_header_selected;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i1, o0);
                    return arg1;
            }
        }
    }

    /** isSelectionComplete()Z */
    public static int isSelectionComplete(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** onCreateTextInputView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/OnSelectionChangedListener;)Landroid/view/View; */
    public static Object onCreateTextInputView(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = api.com.google.android.material.R$layout.mtrl_picker_text_input_date;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
                    iA2 = api.com.google.android.material.R$id.mtrl_picker_text_input_date;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o8 = arg2;
                    o8 = bridge.Runtime.cast(o8, api.com.google.android.material.textfield.TextInputLayout.class);
                    ((api.com.google.android.material.textfield.TextInputLayout) o8).setErrorAccessibilityLiveRegion(i0);
                    arg2 = ((api.com.google.android.material.textfield.TextInputLayout) o8).getEditText();
                    iA3 = api.com.google.android.material.internal.ManufacturerUtils.isDateInputKeyboardMissingSeparatorCharacters();
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 17;
                    ((api.android.widget.TextView) arg2).setInputType(iA3);
                case 2:
                    arg3 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).textInputFormat;
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o4 = arg3;
                    block = 7; continue;
                case 6:
                    arg3 = api.com.google.android.material.datepicker.UtcDates.getDefaultTextInputFormat();
                    block = 5; continue;
                case 7:
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    arg3 = ((api.java.text.SimpleDateFormat) o4).toPattern();
                case 9:
                    o3 = arg3;
                    block = 11; continue;
                case 10:
                    arg3 = ((api.android.view.View) arg1).getResources();
                    arg3 = api.com.google.android.material.datepicker.UtcDates.getDefaultTextInputHint(arg3, o4);
                    block = 9; continue;
                case 11:
                    ((api.com.google.android.material.textfield.TextInputLayout) o8).setPlaceholderText(o3);
                    arg3 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem;
                    if (arg3 == null) { block = 13; continue; }
                case 12:
                    arg3 = ((api.java.text.Format) o4).format(arg3);
                    ((api.android.widget.TextView) arg2).setText(arg3);
                case 13:
                    arg3 = api.com.google.android.material.datepicker.SingleDateSelector$1.$allocate();
                    o1 = arg3;
                    o2 = self;
                    o5 = o8;
                    o6 = arg4;
                    o7 = arg5;
                    ((api.com.google.android.material.datepicker.SingleDateSelector$1) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    ((api.android.widget.TextView) arg2).addTextChangedListener(arg3);
                    arg2 = new api.android.widget.EditText[] {(api.android.widget.EditText) arg2};
                    api.com.google.android.material.datepicker.DateSelector.showKeyboardWithAutoHideBehavior(arg2);
                    return arg1;
            }
        }
    }

    /** select(J)V */
    public static void select(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem = oA1;
        return;
    }

    /** setSelection(Ljava/lang/Long;)V */
    public static void setSelection(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    l0 = api.com.google.android.material.datepicker.UtcDates.canonicalYearMonthDay(l0);
                    arg1 = api.java.lang.Long.valueOf(l0);
                case 3:
                    ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem = arg1;
                    return;
            }
        }
    }

    /** setSelection(Ljava/lang/Object;)V */
    public static void setSelection$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
        ((api.com.google.android.material.datepicker.SingleDateSelector) self).setSelection(arg1);
        return;
    }

    /** setTextInputFormat(Ljava/text/SimpleDateFormat;)V */
    public static void setTextInputFormat(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.SingleDateSelector) self).textInputFormat = arg1;
        return;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.com.google.android.material.datepicker.SingleDateSelector) self).selectedItem;
        ((api.android.os.Parcel) arg1).writeValue(oA2);
        return;
    }
}
