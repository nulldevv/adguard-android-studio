package lowered.com.google.android.material.datepicker;

/** RangeDateSelector.java (com.google.android.material.datepicker.RangeDateSelector) */
public final class RangeDateSelector {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Ljava/lang/CharSequence; */
    public Object error;
    public String invalidRangeEndError;
    public String invalidRangeStartError;
    /** Ljava/lang/Long; */
    public Object proposedTextEnd;
    /** Ljava/lang/Long; */
    public Object proposedTextStart;
    /** Ljava/lang/Long; */
    public Object selectedEndItem;
    /** Ljava/lang/Long; */
    public Object selectedStartItem;
    /** Ljava/text/SimpleDateFormat; */
    public Object textInputFormat;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.datepicker.RangeDateSelector$3.$allocate();
        ((api.com.google.android.material.datepicker.RangeDateSelector$3) o0).$init();
        api.com.google.android.material.datepicker.RangeDateSelector.CREATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = " ";
        ((api.com.google.android.material.datepicker.RangeDateSelector) self).invalidRangeEndError = o0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem = o0;
        ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem = o0;
        ((api.com.google.android.material.datepicker.RangeDateSelector) self).proposedTextStart = o0;
        ((api.com.google.android.material.datepicker.RangeDateSelector) self).proposedTextEnd = o0;
        return;
    }

    /** access$002(Lcom/google/android/material/datepicker/RangeDateSelector;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object access$002(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.RangeDateSelector) arg1).proposedTextStart = arg2;
        return arg2;
    }

    /** access$100(Lcom/google/android/material/datepicker/RangeDateSelector;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/datepicker/OnSelectionChangedListener;)V */
    public static void access$100(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.google.android.material.datepicker.RangeDateSelector) arg1).updateIfValidTextProposal(arg2, arg3, arg4);
        return;
    }

    /** access$202(Lcom/google/android/material/datepicker/RangeDateSelector;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object access$202(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.RangeDateSelector) arg1).proposedTextEnd = arg2;
        return arg2;
    }

    /** access$302(Lcom/google/android/material/datepicker/RangeDateSelector;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object access$302(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.RangeDateSelector) arg1).selectedStartItem = arg2;
        return arg2;
    }

    /** access$402(Lcom/google/android/material/datepicker/RangeDateSelector;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object access$402(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.RangeDateSelector) arg1).selectedEndItem = arg2;
        return arg2;
    }

    /** clearInvalidRange(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/textfield/TextInputLayout;)V */
    public static void clearInvalidRange(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).getError();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).invalidRangeStartError;
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).getError();
                    i0 = ((api.java.lang.String) o0).contentEquals(o2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.textfield.TextInputLayout) arg1).setError(o1);
                case 3:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) arg2).getError();
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = " ";
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) arg2).getError();
                    iA1 = ((api.java.lang.String) arg1).contentEquals(o0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.textfield.TextInputLayout) arg2).setError(o1);
                case 6:
                    return;
            }
        }
    }

    /** isValidRange(JJ)Z */
    public static int isValidRange(Object self, long arg1, long arg2) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = Long.compare(arg1, arg2);
                    if (iA1 > 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** setInvalidRange(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/textfield/TextInputLayout;)V */
    public static void setInvalidRange(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).invalidRangeStartError;
        ((api.com.google.android.material.textfield.TextInputLayout) arg1).setError(o0);
        arg1 = " ";
        ((api.com.google.android.material.textfield.TextInputLayout) arg2).setError(arg1);
        return;
    }

    /** updateError(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/textfield/TextInputLayout;)V */
    public static void updateError(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).getError();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).getError();
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).error = arg1;
                    block = 5; continue;
                case 2:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) arg2).getError();
                    iA1 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) arg2).getError();
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).error = arg1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).error = arg1;
                case 5:
                    return;
            }
        }
    }

    /** updateIfValidTextProposal(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/datepicker/OnSelectionChangedListener;)V */
    public static void updateIfValidTextProposal(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).proposedTextStart;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).proposedTextEnd;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    o2 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).proposedTextEnd;
                    l2 = ((api.java.lang.Long) o2).longValue();
                    i0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).isValidRange(l0, l2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).proposedTextStart;
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem = o0;
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).proposedTextEnd;
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem = o0;
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).getSelection();
                    ((api.com.google.android.material.datepicker.OnSelectionChangedListener) arg3).onSelectionChanged(o0);
                    block = 7; continue;
                case 5:
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).setInvalidRange(arg1, arg2);
                    ((api.com.google.android.material.datepicker.OnSelectionChangedListener) arg3).onIncompleteSelectionChanged();
                    block = 7; continue;
                case 6:
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).clearInvalidRange(arg1, arg2);
                    ((api.com.google.android.material.datepicker.OnSelectionChangedListener) arg3).onIncompleteSelectionChanged();
                case 7:
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).updateError(arg1, arg2);
                    return;
            }
        }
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
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getResources();
                    o1 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    i2 = api.com.google.android.material.R$dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i2);
                    i2 = ((api.android.util.DisplayMetrics) o1).widthPixels;
                    i1 = ((api.android.util.DisplayMetrics) o1).heightPixels;
                    i1 = api.java.lang.Math.min(i2, i1);
                    if (i1 <= i0) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$attr.materialCalendarTheme;
                    block = 3; continue;
                case 2:
                    i0 = api.com.google.android.material.R$attr.materialCalendarFullscreenTheme;
                case 3:
                    o1 = api.com.google.android.material.datepicker.MaterialDatePicker.class;
                    o1 = ((api.java.lang.Class) o1).getCanonicalName();
                    iA1 = api.com.google.android.material.resources.MaterialAttributes.resolveOrThrow(arg1, i0, o1);
                    return iA1;
            }
        }
    }

    /** getDefaultTitleResId()I */
    public static int getDefaultTitleResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$string.mtrl_picker_range_header_title;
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
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).error;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).error;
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
                    o1 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).add(o1);
                case 2:
                    o1 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o0).add(o1);
                case 4:
                    return o0;
            }
        }
    }

    /** getSelectedRanges()Ljava/util/Collection; */
    public static Object getSelectedRanges(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = api.androidx.core.util.Pair.$allocate();
        o2 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem;
        o3 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
        ((api.androidx.core.util.Pair) o1).$init(o2, o3);
        ((api.java.util.ArrayList) o0).add(o1);
        return o0;
    }

    /** getSelection()Landroidx/core/util/Pair; */
    public static Object getSelection(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.core.util.Pair.$allocate();
        o1 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem;
        o2 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
        ((api.androidx.core.util.Pair) o0).$init(o1, o2);
        return o0;
    }

    /** getSelection()Ljava/lang/Object; */
    public static Object getSelection$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).getSelection();
        return o0;
    }

    /** getSelectionContentDescription(Landroid/content/Context;)Ljava/lang/String; */
    public static Object getSelectionContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem;
                    o1 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
                    o0 = api.com.google.android.material.datepicker.DateStrings.getDateRangeString(o0, o1);
                    o1 = ((api.androidx.core.util.Pair) o0).first;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = api.com.google.android.material.R$string.mtrl_picker_announce_current_selection_none;
                    o1 = ((api.android.content.res.Resources) arg1).getString(i1);
                    block = 3; continue;
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                case 3:
                    o0 = ((api.androidx.core.util.Pair) o0).second;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = api.com.google.android.material.R$string.mtrl_picker_announce_current_selection_none;
                    o0 = ((api.android.content.res.Resources) arg1).getString(i0);
                    block = 6; continue;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                case 6:
                    i2 = api.com.google.android.material.R$string.mtrl_picker_announce_current_range_selection;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o0};
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i2, o0);
                    return arg1;
            }
        }
    }

    /** getSelectionDisplayString(Landroid/content/Context;)Ljava/lang/String; */
    public static Object getSelectionDisplayString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    i0 = api.com.google.android.material.R$string.mtrl_picker_range_header_unselected;
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i0);
                    return arg1;
                case 3:
                    o1 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = api.com.google.android.material.R$string.mtrl_picker_range_header_only_start_selected;
                    l2 = ((api.java.lang.Long) o0).longValue();
                    o0 = api.com.google.android.material.datepicker.DateStrings.getDateString(l2);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i1, o0);
                    return arg1;
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    i0 = api.com.google.android.material.R$string.mtrl_picker_range_header_only_end_selected;
                    l1 = ((api.java.lang.Long) o1).longValue();
                    o1 = api.com.google.android.material.datepicker.DateStrings.getDateString(l1);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i0, o1);
                    return arg1;
                case 7:
                    o0 = api.com.google.android.material.datepicker.DateStrings.getDateRangeString(o0, o1);
                    i1 = api.com.google.android.material.R$string.mtrl_picker_range_header_selected;
                    o2 = ((api.androidx.core.util.Pair) o0).first;
                    o0 = ((api.androidx.core.util.Pair) o0).second;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o0};
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i1, o0);
                    return arg1;
            }
        }
    }

    /** isSelectionComplete()Z */
    public static int isSelectionComplete(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    o2 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
                    l2 = ((api.java.lang.Long) o2).longValue();
                    i0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).isValidRange(l0, l2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** onCreateTextInputView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/OnSelectionChangedListener;)Landroid/view/View; */
    public static Object onCreateTextInputView(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    i0 = api.com.google.android.material.R$layout.mtrl_picker_text_input_date_range;
                    i1 = 0;
                    o1 = null;
                    o2 = arg1;
                    o3 = arg2;
                    o10 = ((api.android.view.LayoutInflater) o2).inflate(i0, o3, i1);
                    i0 = api.com.google.android.material.R$id.mtrl_picker_text_input_range_start;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o11 = o0;
                    o11 = bridge.Runtime.cast(o11, api.com.google.android.material.textfield.TextInputLayout.class);
                    i0 = api.com.google.android.material.R$id.mtrl_picker_text_input_range_end;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o12 = o0;
                    o12 = bridge.Runtime.cast(o12, api.com.google.android.material.textfield.TextInputLayout.class);
                    ((api.com.google.android.material.textfield.TextInputLayout) o11).setErrorAccessibilityLiveRegion(i1);
                    ((api.com.google.android.material.textfield.TextInputLayout) o12).setErrorAccessibilityLiveRegion(i1);
                    o13 = ((api.com.google.android.material.textfield.TextInputLayout) o11).getEditText();
                    o14 = ((api.com.google.android.material.textfield.TextInputLayout) o12).getEditText();
                    i0 = api.com.google.android.material.internal.ManufacturerUtils.isDateInputKeyboardMissingSeparatorCharacters();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 17;
                    ((api.android.widget.TextView) o13).setInputType(i0);
                    ((api.android.widget.TextView) o14).setInputType(i0);
                case 2:
                    o0 = ((api.android.view.View) o10).getResources();
                    i2 = api.com.google.android.material.R$string.mtrl_picker_invalid_range;
                    o0 = ((api.android.content.res.Resources) o0).getString(i2);
                    ((api.com.google.android.material.datepicker.RangeDateSelector) o9).invalidRangeStartError = o0;
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) o9).textInputFormat;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o15 = o0;
                    block = 7; continue;
                case 6:
                    o0 = api.com.google.android.material.datepicker.UtcDates.getDefaultTextInputFormat();
                    block = 5; continue;
                case 7:
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) o9).selectedStartItem;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.text.Format) o15).format(o0);
                    ((api.android.widget.TextView) o13).setText(o0);
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) o9).selectedStartItem;
                    ((api.com.google.android.material.datepicker.RangeDateSelector) o9).proposedTextStart = o0;
                case 9:
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) o9).selectedEndItem;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.java.text.Format) o15).format(o0);
                    ((api.android.widget.TextView) o14).setText(o0);
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) o9).selectedEndItem;
                    ((api.com.google.android.material.datepicker.RangeDateSelector) o9).proposedTextEnd = o0;
                case 11:
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.java.text.SimpleDateFormat) o15).toPattern();
                case 13:
                    o8 = o0;
                    block = 15; continue;
                case 14:
                    o0 = ((api.android.view.View) o10).getResources();
                    o0 = api.com.google.android.material.datepicker.UtcDates.getDefaultTextInputHint(o0, o15);
                    block = 13; continue;
                case 15:
                    ((api.com.google.android.material.textfield.TextInputLayout) o11).setPlaceholderText(o8);
                    ((api.com.google.android.material.textfield.TextInputLayout) o12).setPlaceholderText(o8);
                    o7 = api.com.google.android.material.datepicker.RangeDateSelector$1.$allocate();
                    o0 = o7;
                    o1 = self;
                    o2 = o8;
                    o3 = o15;
                    o4 = o11;
                    o5 = arg4;
                    o6 = o11;
                    o9 = o7;
                    o7 = o12;
                    o16 = o8;
                    o8 = arg5;
                    ((api.com.google.android.material.datepicker.RangeDateSelector$1) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    ((api.android.widget.TextView) o13).addTextChangedListener(o9);
                    o9 = api.com.google.android.material.datepicker.RangeDateSelector$2.$allocate();
                    o0 = o9;
                    o2 = o16;
                    o4 = o12;
                    ((api.com.google.android.material.datepicker.RangeDateSelector$2) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    ((api.android.widget.TextView) o14).addTextChangedListener(o9);
                    o0 = new api.android.widget.EditText[] {(api.android.widget.EditText) o13, (api.android.widget.EditText) o14};
                    api.com.google.android.material.datepicker.DateSelector.showKeyboardWithAutoHideBehavior(o0);
                    return o10;
            }
        }
    }

    /** select(J)V */
    public static void select(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.Long.valueOf(arg1);
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem = oA1;
                    block = 6; continue;
                case 2:
                    o1 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
                    if (o1 != null) { block = 5; continue; }
                case 3:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    i0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).isValidRange(l0, arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.java.lang.Long.valueOf(arg1);
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem = oA1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem = o0;
                    oA1 = api.java.lang.Long.valueOf(arg1);
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem = oA1;
                case 6:
                    return;
            }
        }
    }

    /** setSelection(Landroidx/core/util/Pair;)V */
    public static void setSelection(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.util.Pair) arg1).first;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.core.util.Pair) arg1).second;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                    l0 = ((api.java.lang.Long) o0).longValue();
                    o2 = ((api.androidx.core.util.Pair) arg1).second;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    l2 = ((api.java.lang.Long) o2).longValue();
                    i0 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).isValidRange(l0, l2);
                    api.androidx.core.util.Preconditions.checkArgument(i0);
                case 3:
                    o0 = ((api.androidx.core.util.Pair) arg1).first;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = o1;
                    block = 6; continue;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                    l2 = ((api.java.lang.Long) o0).longValue();
                    l2 = api.com.google.android.material.datepicker.UtcDates.canonicalYearMonthDay(l2);
                    o0 = api.java.lang.Long.valueOf(l2);
                case 6:
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem = o0;
                    arg1 = ((api.androidx.core.util.Pair) arg1).second;
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    l0 = api.com.google.android.material.datepicker.UtcDates.canonicalYearMonthDay(l0);
                    o1 = api.java.lang.Long.valueOf(l0);
                case 9:
                    ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem = o1;
                    return;
            }
        }
    }

    /** setSelection(Ljava/lang/Object;)V */
    public static void setSelection$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.core.util.Pair.class);
        ((api.com.google.android.material.datepicker.RangeDateSelector) self).setSelection(arg1);
        return;
    }

    /** setTextInputFormat(Ljava/text/SimpleDateFormat;)V */
    public static void setTextInputFormat(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.RangeDateSelector) self).textInputFormat = arg1;
        return;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedStartItem;
        ((api.android.os.Parcel) arg1).writeValue(oA2);
        oA2 = ((api.com.google.android.material.datepicker.RangeDateSelector) self).selectedEndItem;
        ((api.android.os.Parcel) arg1).writeValue(oA2);
        return;
    }
}
