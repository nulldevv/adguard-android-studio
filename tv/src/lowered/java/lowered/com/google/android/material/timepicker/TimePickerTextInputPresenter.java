package lowered.com.google.android.material.timepicker;

/** TimePickerTextInputPresenter.java (com.google.android.material.timepicker.TimePickerTextInputPresenter) */
public final class TimePickerTextInputPresenter {
    /** Lcom/google/android/material/timepicker/TimePickerTextInputKeyController; */
    public Object controller;
    /** Landroid/widget/EditText; */
    public Object hourEditText;
    /** Lcom/google/android/material/timepicker/ChipTextInputComboView; */
    public Object hourTextInput;
    /** Landroid/text/TextWatcher; */
    public Object hourTextWatcher;
    /** Landroid/widget/EditText; */
    public Object minuteEditText;
    /** Lcom/google/android/material/timepicker/ChipTextInputComboView; */
    public Object minuteTextInput;
    /** Landroid/text/TextWatcher; */
    public Object minuteTextWatcher;
    /** Lcom/google/android/material/timepicker/TimeModel; */
    public Object time;
    /** Landroid/widget/LinearLayout; */
    public Object timePickerView;
    /** Lcom/google/android/material/button/MaterialButtonToggleGroup; */
    public Object toggle;

    /** <init>(Landroid/widget/LinearLayout;Lcom/google/android/material/timepicker/TimeModel;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.com.google.android.material.timepicker.TimePickerTextInputPresenter$1.$allocate();
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$1) o0).$init(self);
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteTextWatcher = o0;
                    o0 = api.com.google.android.material.timepicker.TimePickerTextInputPresenter$2.$allocate();
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$2) o0).$init(self);
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourTextWatcher = o0;
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).timePickerView = arg1;
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).time = arg2;
                    o0 = ((api.android.view.View) arg1).getResources();
                    i1 = api.com.google.android.material.R$id.material_minute_text_input;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.timepicker.ChipTextInputComboView.class);
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteTextInput = o1;
                    i2 = api.com.google.android.material.R$id.material_hour_text_input;
                    o2 = ((api.android.view.View) arg1).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.timepicker.ChipTextInputComboView.class);
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourTextInput = o2;
                    i3 = api.com.google.android.material.R$id.material_label;
                    o3 = ((api.android.view.View) o1).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    i4 = api.com.google.android.material.R$id.material_label;
                    o4 = ((api.android.view.View) o2).findViewById(i4);
                    o4 = bridge.Runtime.cast(o4, api.android.widget.TextView.class);
                    i5 = api.com.google.android.material.R$string.material_timepicker_minute;
                    o5 = ((api.android.content.res.Resources) o0).getString(i5);
                    ((api.android.widget.TextView) o3).setText(o5);
                    i3 = api.com.google.android.material.R$string.material_timepicker_hour;
                    o0 = ((api.android.content.res.Resources) o0).getString(i3);
                    ((api.android.widget.TextView) o4).setText(o0);
                    i0 = api.com.google.android.material.R$id.selection_type;
                    i3 = 12;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o1).setTag(i0, o3);
                    i0 = api.com.google.android.material.R$id.selection_type;
                    i3 = 10;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o2).setTag(i0, o3);
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) arg2).format;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).setupPeriodToggle();
                case 2:
                    o0 = api.com.google.android.material.timepicker.TimePickerTextInputPresenter$3.$allocate();
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$3) o0).$init(self);
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o2).setOnClickListener(o0);
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o1).setOnClickListener(o0);
                    o0 = ((api.com.google.android.material.timepicker.TimeModel) arg2).getHourInputValidator();
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o2).addInputFilter(o0);
                    o0 = ((api.com.google.android.material.timepicker.TimeModel) arg2).getMinuteInputValidator();
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o1).addInputFilter(o0);
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) o2).getTextInput();
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getEditText();
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourEditText = o0;
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) o1).getTextInput();
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getEditText();
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteEditText = o0;
                    o0 = api.com.google.android.material.timepicker.TimePickerTextInputKeyController.$allocate();
                    ((api.com.google.android.material.timepicker.TimePickerTextInputKeyController) o0).$init(o2, o1, arg2);
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).controller = o0;
                    o0 = api.com.google.android.material.timepicker.TimePickerTextInputPresenter$4.$allocate();
                    o3 = ((api.android.view.View) arg1).getContext();
                    i4 = api.com.google.android.material.R$string.material_hour_selection;
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$4) o0).$init(self, o3, i4, arg2);
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o2).setChipDelegate(o0);
                    o0 = api.com.google.android.material.timepicker.TimePickerTextInputPresenter$5.$allocate();
                    arg1 = ((api.android.view.View) arg1).getContext();
                    i2 = api.com.google.android.material.R$string.material_minute_selection;
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter$5) o0).$init(self, arg1, i2, arg2);
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o1).setChipDelegate(o0);
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).initialize();
                    return;
            }
        }
    }

    /** a(Lcom/google/android/material/timepicker/TimePickerTextInputPresenter;Lcom/google/android/material/button/MaterialButtonToggleGroup;IZ)V */
    public static void a(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) arg1).lambda$setupPeriodToggle$0(arg2, arg3, arg4);
        return;
    }

    /** access$000(Lcom/google/android/material/timepicker/TimePickerTextInputPresenter;)Lcom/google/android/material/timepicker/TimeModel; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) arg1).time;
        return arg1;
    }

    /** addTextWatchers()V */
    public static void addTextWatchers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourEditText;
        o1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourTextWatcher;
        ((api.android.widget.TextView) o0).addTextChangedListener(o1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteEditText;
        o1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteTextWatcher;
        ((api.android.widget.TextView) o0).addTextChangedListener(o1);
        return;
    }

    /** lambda$setupPeriodToggle$0(Lcom/google/android/material/button/MaterialButtonToggleGroup;IZ)V */
    public static void lambda$setupPeriodToggle$0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = api.com.google.android.material.R$id.material_clock_period_pm_button;
                    if (arg2 != iA1) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    oA2 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).time;
                    ((api.com.google.android.material.timepicker.TimeModel) oA2).setPeriod(iA1);
                    return;
            }
        }
    }

    /** removeTextWatchers()V */
    public static void removeTextWatchers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourEditText;
        o1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourTextWatcher;
        ((api.android.widget.TextView) o0).removeTextChangedListener(o1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteEditText;
        o1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteTextWatcher;
        ((api.android.widget.TextView) o0).removeTextChangedListener(o1);
        return;
    }

    /** setCursorDrawableColor(Landroid/widget/EditText;I)V */
    public static void setCursorDrawableColor(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA1 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.widget.TextView.class;
                case 1:
                    try {
                        o1 = ((api.android.view.View) arg1).getContext();
                        o2 = "mCursorDrawableRes";
                        o2 = ((api.java.lang.Class) o0).getDeclaredField(o2);
                        i3 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o2).setAccessible(i3);
                        i2 = ((api.java.lang.reflect.Field) o2).getInt(arg1);
                        o4 = "mEditor";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o4);
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i3);
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                        o0 = ((api.java.lang.Object) arg1).$getClass();
                        o4 = "mCursorDrawable";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o4);
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i3);
                        o1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o1, i2);
                        o2 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                        ((api.android.graphics.drawable.Drawable) o1).setColorFilter(arg2, o2);
                        oA1 = new api.android.graphics.drawable.Drawable[] {(api.android.graphics.drawable.Drawable) o1, (api.android.graphics.drawable.Drawable) o1};
                        ((api.java.lang.reflect.Field) o0).set(arg1, oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** setTime(Lcom/google/android/material/timepicker/TimeModel;)V */
    public static void setTime(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).removeTextWatchers();
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).timePickerView;
        o0 = ((api.android.view.View) o0).getResources();
        o0 = ((api.android.content.res.Resources) o0).getConfiguration();
        o0 = ((api.android.content.res.Configuration) o0).locale;
        i1 = ((api.com.google.android.material.timepicker.TimeModel) arg1).minute;
        o1 = api.java.lang.Integer.valueOf(i1);
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
        o2 = "%02d";
        o1 = api.java.lang.String.format(o0, o2, o1);
        iA1 = ((api.com.google.android.material.timepicker.TimeModel) arg1).getHourForDisplay();
        arg1 = api.java.lang.Integer.valueOf(iA1);
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        arg1 = api.java.lang.String.format(o0, o2, arg1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteTextInput;
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) o0).setText(o1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourTextInput;
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) o0).setText(arg1);
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).addTextWatchers();
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).updateSelection();
        return;
    }

    /** setupPeriodToggle()V */
    public static void setupPeriodToggle(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).timePickerView;
        i1 = api.com.google.android.material.R$id.material_clock_period_toggle;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.button.MaterialButtonToggleGroup.class);
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).toggle = o0;
        o1 = api.com.google.android.material.timepicker.d.$allocate();
        ((api.com.google.android.material.timepicker.d) o1).$init(self);
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) o0).addOnButtonCheckedListener(o1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).toggle;
        i1 = 0;
        o1 = null;
        ((api.android.view.View) o0).setVisibility(i1);
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).updateSelection();
        return;
    }

    /** updateSelection()V */
    public static void updateSelection(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).toggle;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).time;
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) o1).period;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = api.com.google.android.material.R$id.material_clock_period_am_button;
                    block = 5; continue;
                case 4:
                    i1 = api.com.google.android.material.R$id.material_clock_period_pm_button;
                case 5:
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) o0).check(i1);
                    return;
            }
        }
    }

    /** clearCheck()V */
    public static void clearCheck(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteTextInput;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) o0).setChecked(i1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourTextInput;
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) o0).setChecked(i1);
        return;
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).timePickerView;
                    o0 = ((api.android.view.ViewGroup) o0).getFocusedChild();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.com.google.android.material.internal.ViewUtils.hideKeyboard(o0);
                case 2:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).timePickerView;
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                    return;
            }
        }
    }

    /** initialize()V */
    public static void initialize$2(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).addTextWatchers();
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).time;
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).setTime(o0);
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).controller;
        ((api.com.google.android.material.timepicker.TimePickerTextInputKeyController) o0).bind();
        return;
    }

    /** invalidate()V */
    public static void invalidate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).time;
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).setTime(o0);
        return;
    }

    /** onSelectionChanged(I)V */
    public static void onSelectionChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).time;
                    ((api.com.google.android.material.timepicker.TimeModel) o0).selection = arg1;
                    o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteTextInput;
                    i1 = 12;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (arg1 != i1) { block = 2; continue; }
                case 1:
                    i1 = i3;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o0).setChecked(i1);
                    o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourTextInput;
                    i1 = 10;
                    if (arg1 != i1) { block = 5; continue; }
                case 4:
                    i2 = i3;
                case 5:
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o0).setChecked(i2);
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).updateSelection();
                    return;
            }
        }
    }

    /** resetChecked()V */
    public static void resetChecked(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).minuteTextInput;
                    o1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).time;
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) o1).selection;
                    i2 = 12;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = i4;
                    block = 3; continue;
                case 2:
                    i1 = i3;
                case 3:
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o0).setChecked(i1);
                    o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).hourTextInput;
                    o1 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).time;
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) o1).selection;
                    i2 = 10;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i3 = i4;
                case 5:
                    ((api.com.google.android.material.timepicker.ChipTextInputComboView) o0).setChecked(i3);
                    return;
            }
        }
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).timePickerView;
        i1 = 0;
        o1 = null;
        ((api.android.view.View) o0).setVisibility(i1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).time;
        i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).selection;
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) self).onSelectionChanged(i0);
        return;
    }
}
