package lowered.com.google.android.material.timepicker;

/** MaterialTimePicker.java (com.google.android.material.timepicker.MaterialTimePicker) */
public final class MaterialTimePicker {
    public static final int INPUT_MODE_CLOCK = 0;
    public static final String INPUT_MODE_EXTRA = "TIME_PICKER_INPUT_MODE";
    public static final int INPUT_MODE_KEYBOARD = 1;
    public static final String NEGATIVE_BUTTON_TEXT_EXTRA = "TIME_PICKER_NEGATIVE_BUTTON_TEXT";
    public static final String NEGATIVE_BUTTON_TEXT_RES_EXTRA = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES";
    public static final String OVERRIDE_THEME_RES_ID = "TIME_PICKER_OVERRIDE_THEME_RES_ID";
    public static final String POSITIVE_BUTTON_TEXT_EXTRA = "TIME_PICKER_POSITIVE_BUTTON_TEXT";
    public static final String POSITIVE_BUTTON_TEXT_RES_EXTRA = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES";
    public static final String TIME_MODEL_EXTRA = "TIME_PICKER_TIME_MODEL";
    public static final String TITLE_RES_EXTRA = "TIME_PICKER_TITLE_RES";
    public static final String TITLE_TEXT_EXTRA = "TIME_PICKER_TITLE_TEXT";
    /** Lcom/google/android/material/timepicker/TimePickerPresenter; */
    public Object activePresenter;
    /** Landroid/widget/Button; */
    public Object cancelButton;
    /** Ljava/util/Set; */
    public Object cancelListeners;
    public int clockIcon;
    /** Ljava/util/Set; */
    public Object dismissListeners;
    public int inputMode;
    public int keyboardIcon;
    /** Lcom/google/android/material/button/MaterialButton; */
    public Object modeButton;
    /** Ljava/util/Set; */
    public Object negativeButtonListeners;
    /** Ljava/lang/CharSequence; */
    public Object negativeButtonText;
    public int negativeButtonTextResId;
    public int overrideThemeResId;
    /** Ljava/util/Set; */
    public Object positiveButtonListeners;
    /** Ljava/lang/CharSequence; */
    public Object positiveButtonText;
    public int positiveButtonTextResId;
    /** Landroid/view/ViewStub; */
    public Object textInputStub;
    /** Lcom/google/android/material/timepicker/TimeModel; */
    public Object time;
    /** Lcom/google/android/material/timepicker/TimePickerClockPresenter; */
    public Object timePickerClockPresenter;
    /** Lcom/google/android/material/timepicker/TimePickerTextInputPresenter; */
    public Object timePickerTextInputPresenter;
    /** Lcom/google/android/material/timepicker/TimePickerView; */
    public Object timePickerView;
    public int titleResId;
    /** Ljava/lang/CharSequence; */
    public Object titleText;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.DialogFragment) self).$init();
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonListeners = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonListeners = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).cancelListeners = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).dismissListeners = o0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).titleResId = i0;
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonTextResId = i0;
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonTextResId = i0;
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).inputMode = i0;
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).overrideThemeResId = i0;
        return;
    }

    /** access$1000(Lcom/google/android/material/timepicker/MaterialTimePicker;)Ljava/util/Set; */
    public static Object access$1000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) arg1).negativeButtonListeners;
        return arg1;
    }

    /** access$1100(Lcom/google/android/material/timepicker/MaterialTimePicker;)I */
    public static int access$1100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) arg1).inputMode;
        return iA0;
    }

    /** access$1102(Lcom/google/android/material/timepicker/MaterialTimePicker;I)I */
    public static int access$1102(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.timepicker.MaterialTimePicker) arg1).inputMode = arg2;
        return arg2;
    }

    /** access$1200(Lcom/google/android/material/timepicker/MaterialTimePicker;)Lcom/google/android/material/button/MaterialButton; */
    public static Object access$1200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) arg1).modeButton;
        return arg1;
    }

    /** access$1300(Lcom/google/android/material/timepicker/MaterialTimePicker;Lcom/google/android/material/button/MaterialButton;)V */
    public static void access$1300(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.timepicker.MaterialTimePicker) arg1).updateInputMode(arg2);
        return;
    }

    /** access$1400(Lcom/google/android/material/timepicker/MaterialTimePicker$Builder;)Lcom/google/android/material/timepicker/MaterialTimePicker; */
    public static Object access$1400(Object arg1) throws Throwable {
        arg1 = api.com.google.android.material.timepicker.MaterialTimePicker.newInstance(arg1);
        return arg1;
    }

    /** access$900(Lcom/google/android/material/timepicker/MaterialTimePicker;)Ljava/util/Set; */
    public static Object access$900(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) arg1).positiveButtonListeners;
        return arg1;
    }

    /** dataForMode(I)Landroid/util/Pair; */
    public static Object dataForMode(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    oA1 = api.android.util.Pair.$allocate();
                    i0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).clockIcon;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.com.google.android.material.R$string.material_timepicker_clock_mode_description;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.android.util.Pair) oA1).$init(o0, o1);
                    return oA1;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no icon for mode: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 4:
                    oA1 = api.android.util.Pair.$allocate();
                    i0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).keyboardIcon;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.com.google.android.material.R$string.material_timepicker_text_input_mode_description;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.android.util.Pair) oA1).$init(o0, o1);
                    return oA1;
            }
        }
    }

    /** g(Lcom/google/android/material/timepicker/MaterialTimePicker;)V */
    public static void g(Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.MaterialTimePicker) arg1).lambda$onViewCreated$0();
        return;
    }

    /** getThemeResId()I */
    public static int getThemeResId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).overrideThemeResId;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    i1 = api.com.google.android.material.R$attr.materialTimePickerTheme;
                    o0 = api.com.google.android.material.resources.MaterialAttributes.resolve(o0, i1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = ((api.android.util.TypedValue) o0).data;
                case 5:
                    return i0;
            }
        }
    }

    /** initializeOrRetrieveActivePresenterForMode(ILcom/google/android/material/timepicker/TimePickerView;Landroid/view/ViewStub;)Lcom/google/android/material/timepicker/TimePickerPresenter; */
    public static Object initializeOrRetrieveActivePresenterForMode(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerClockPresenter;
                    if (oA1 != null) { block = 3; continue; }
                case 2:
                    oA1 = api.com.google.android.material.timepicker.TimePickerClockPresenter.$allocate();
                    arg3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time;
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) oA1).$init(arg2, arg3);
                case 3:
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerClockPresenter = oA1;
                    return oA1;
                case 4:
                    oA1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerTextInputPresenter;
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    oA1 = ((api.android.view.ViewStub) arg3).inflate();
                    oA1 = bridge.Runtime.cast(oA1, api.android.widget.LinearLayout.class);
                    arg2 = api.com.google.android.material.timepicker.TimePickerTextInputPresenter.$allocate();
                    arg3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time;
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) arg2).$init(oA1, arg3);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerTextInputPresenter = arg2;
                case 6:
                    oA1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerTextInputPresenter;
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) oA1).clearCheck();
                    oA1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerTextInputPresenter;
                    return oA1;
            }
        }
    }

    /** lambda$onViewCreated$0()V */
    public static void lambda$onViewCreated$0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).activePresenter;
                    i1 = (o0 instanceof api.com.google.android.material.timepicker.TimePickerTextInputPresenter ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.timepicker.TimePickerTextInputPresenter.class);
                    ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) o0).resetChecked();
                case 2:
                    return;
            }
        }
    }

    /** newInstance(Lcom/google/android/material/timepicker/MaterialTimePicker$Builder;)Lcom/google/android/material/timepicker/MaterialTimePicker; */
    public static Object newInstance(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.timepicker.MaterialTimePicker.$allocate();
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) o0).$init();
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = "TIME_PICKER_TIME_MODEL";
                    o3 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$000(arg1);
                    ((api.android.os.Bundle) o1).putParcelable(o2, o3);
                    o2 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$100(arg1);
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o2 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$100(arg1);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o3 = "TIME_PICKER_INPUT_MODE";
                    ((api.android.os.BaseBundle) o1).putInt(o3, i2);
                case 2:
                    o2 = "TIME_PICKER_TITLE_RES";
                    i3 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$200(arg1);
                    ((api.android.os.BaseBundle) o1).putInt(o2, i3);
                    o2 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$300(arg1);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = "TIME_PICKER_TITLE_TEXT";
                    o3 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$300(arg1);
                    ((api.android.os.Bundle) o1).putCharSequence(o2, o3);
                case 4:
                    o2 = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES";
                    i3 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$400(arg1);
                    ((api.android.os.BaseBundle) o1).putInt(o2, i3);
                    o2 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$500(arg1);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o2 = "TIME_PICKER_POSITIVE_BUTTON_TEXT";
                    o3 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$500(arg1);
                    ((api.android.os.Bundle) o1).putCharSequence(o2, o3);
                case 6:
                    o2 = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES";
                    i3 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$600(arg1);
                    ((api.android.os.BaseBundle) o1).putInt(o2, i3);
                    o2 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$700(arg1);
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o2 = "TIME_PICKER_NEGATIVE_BUTTON_TEXT";
                    o3 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$700(arg1);
                    ((api.android.os.Bundle) o1).putCharSequence(o2, o3);
                case 8:
                    o2 = "TIME_PICKER_OVERRIDE_THEME_RES_ID";
                    iA0 = api.com.google.android.material.timepicker.MaterialTimePicker$Builder.access$800(arg1);
                    ((api.android.os.BaseBundle) o1).putInt(o2, iA0);
                    ((api.androidx.fragment.app.Fragment) o0).setArguments(o1);
                    return o0;
            }
        }
    }

    /** restoreState(Landroid/os/Bundle;)V */
    public static void restoreState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "TIME_PICKER_TIME_MODEL";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.timepicker.TimeModel.class);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time = o0;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.timepicker.TimeModel.$allocate();
                    ((api.com.google.android.material.timepicker.TimeModel) o0).$init();
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time = o0;
                case 4:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time;
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).format;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = i2;
                case 7:
                    o0 = "TIME_PICKER_INPUT_MODE";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i1);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).inputMode = i0;
                    o0 = "TIME_PICKER_TITLE_RES";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i2);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).titleResId = i0;
                    o0 = "TIME_PICKER_TITLE_TEXT";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).titleText = o0;
                    o0 = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i2);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonTextResId = i0;
                    o0 = "TIME_PICKER_POSITIVE_BUTTON_TEXT";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonText = o0;
                    o0 = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i2);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonTextResId = i0;
                    o0 = "TIME_PICKER_NEGATIVE_BUTTON_TEXT";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonText = o0;
                    o0 = "TIME_PICKER_OVERRIDE_THEME_RES_ID";
                    iA1 = ((api.android.os.BaseBundle) arg1).getInt(o0, i2);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).overrideThemeResId = iA1;
                    return;
            }
        }
    }

    /** updateCancelButtonVisibility()V */
    public static void updateCancelButtonVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).cancelButton;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i1 = ((api.androidx.fragment.app.DialogFragment) self).isCancelable();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    block = 4; continue;
                case 3:
                    i1 = 8;
                case 4:
                    ((api.android.view.View) o0).setVisibility(i1);
                case 5:
                    return;
            }
        }
    }

    /** updateInputMode(Lcom/google/android/material/button/MaterialButton;)V */
    public static void updateInputMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerView;
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).textInputStub;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).activePresenter;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.timepicker.TimePickerPresenter) o0).hide();
                case 6:
                    i0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).inputMode;
                    o1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerView;
                    o2 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).textInputStub;
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).initializeOrRetrieveActivePresenterForMode(i0, o1, o2);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).activePresenter = o0;
                    ((api.com.google.android.material.timepicker.TimePickerPresenter) o0).show();
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).activePresenter;
                    ((api.com.google.android.material.timepicker.TimePickerPresenter) o0).invalidate();
                    i0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).inputMode;
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).dataForMode(i0);
                    o1 = ((api.android.util.Pair) o0).first;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.com.google.android.material.button.MaterialButton) arg1).setIconResource(i1);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getResources();
                    o0 = ((api.android.util.Pair) o0).second;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o0 = ((api.android.content.res.Resources) o1).getString(i0);
                    ((api.android.view.View) arg1).setContentDescription(o0);
                    i0 = 4;
                    ((api.android.view.View) arg1).sendAccessibilityEvent(i0);
                case 7:
                    return;
            }
        }
    }

    /** addOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Z */
    public static int addOnCancelListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).cancelListeners;
        iA1 = ((api.java.util.Set) o0).add(arg1);
        return iA1;
    }

    /** addOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Z */
    public static int addOnDismissListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).dismissListeners;
        iA1 = ((api.java.util.Set) o0).add(arg1);
        return iA1;
    }

    /** addOnNegativeButtonClickListener(Landroid/view/View$OnClickListener;)Z */
    public static int addOnNegativeButtonClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonListeners;
        iA1 = ((api.java.util.Set) o0).add(arg1);
        return iA1;
    }

    /** addOnPositiveButtonClickListener(Landroid/view/View$OnClickListener;)Z */
    public static int addOnPositiveButtonClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonListeners;
        iA1 = ((api.java.util.Set) o0).add(arg1);
        return iA1;
    }

    /** clearOnCancelListeners()V */
    public static void clearOnCancelListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).cancelListeners;
        ((api.java.util.Set) o0).clear();
        return;
    }

    /** clearOnDismissListeners()V */
    public static void clearOnDismissListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).dismissListeners;
        ((api.java.util.Set) o0).clear();
        return;
    }

    /** clearOnNegativeButtonClickListeners()V */
    public static void clearOnNegativeButtonClickListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonListeners;
        ((api.java.util.Set) o0).clear();
        return;
    }

    /** clearOnPositiveButtonClickListeners()V */
    public static void clearOnPositiveButtonClickListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonListeners;
        ((api.java.util.Set) o0).clear();
        return;
    }

    /** getHour()I */
    public static int getHour(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time;
        i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).hour;
        i0 = i0 % 24;
        return i0;
    }

    /** getInputMode()I */
    public static int getInputMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).inputMode;
        return i0;
    }

    /** getMinute()I */
    public static int getMinute(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time;
        i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).minute;
        return i0;
    }

    /** getTimePickerClockPresenter()Lcom/google/android/material/timepicker/TimePickerClockPresenter; */
    public static Object getTimePickerClockPresenter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerClockPresenter;
        return o0;
    }

    /** onCancel(Landroid/content/DialogInterface;)V */
    public static void onCancel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).cancelListeners;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.content.DialogInterface$OnCancelListener.class);
                    ((api.android.content.DialogInterface$OnCancelListener) o1).onCancel(arg1);
                    block = 1; continue;
                case 3:
                    ((api.androidx.fragment.app.DialogFragment) self).$parent$onCancel(arg1);
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.DialogFragment) self).$parent$onCreate(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                case 2:
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).restoreState(arg1);
                    return;
            }
        }
    }

    /** onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog; */
    public static Object onCreateDialog(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        arg1 = api.android.app.Dialog.$allocate();
        o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
        i1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).getThemeResId();
        ((api.android.app.Dialog) arg1).$init(o0, i1);
        o0 = ((api.android.app.Dialog) arg1).getContext();
        i1 = api.com.google.android.material.R$attr.colorSurface;
        o2 = api.com.google.android.material.timepicker.MaterialTimePicker.class;
        o2 = ((api.java.lang.Class) o2).getCanonicalName();
        i1 = api.com.google.android.material.resources.MaterialAttributes.resolveOrThrow(o0, i1, o2);
        o2 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        i3 = api.com.google.android.material.R$attr.materialTimePickerStyle;
        i4 = api.com.google.android.material.R$style.Widget_MaterialComponents_TimePicker;
        i5 = 0;
        o5 = null;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o2).$init(o0, o5, i3, i4);
        o3 = api.com.google.android.material.R$styleable.MaterialTimePicker;
        i4 = api.com.google.android.material.R$attr.materialTimePickerStyle;
        i6 = api.com.google.android.material.R$style.Widget_MaterialComponents_TimePicker;
        o3 = ((api.android.content.Context) o0).obtainStyledAttributes(o5, o3, i4, i6);
        i4 = api.com.google.android.material.R$styleable.MaterialTimePicker_clockIcon;
        i5 = 0;
        o5 = null;
        i4 = ((api.android.content.res.TypedArray) o3).getResourceId(i4, i5);
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).clockIcon = i4;
        i4 = api.com.google.android.material.R$styleable.MaterialTimePicker_keyboardIcon;
        i4 = ((api.android.content.res.TypedArray) o3).getResourceId(i4, i5);
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).keyboardIcon = i4;
        ((api.android.content.res.TypedArray) o3).recycle();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o2).initializeElevationOverlay(o0);
        o0 = api.android.content.res.ColorStateList.valueOf(i1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o2).setFillColor(o0);
        o0 = ((api.android.app.Dialog) arg1).getWindow();
        ((api.android.view.Window) o0).setBackgroundDrawable(o2);
        i1 = 1;
        ((api.android.view.Window) o0).requestFeature(i1);
        i1 = -2;
        ((api.android.view.Window) o0).setLayout(i1, i1);
        o0 = ((api.android.view.Window) o0).getDecorView();
        i0 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(o0));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o2).setElevation(Float.intBitsToFloat(i0));
        return arg1;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = api.com.google.android.material.R$layout.material_timepicker_dialog;
                    arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    iA2 = api.com.google.android.material.R$id.material_timepicker_view;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.timepicker.TimePickerView.class);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerView = arg2;
                    ((api.com.google.android.material.timepicker.TimePickerView) arg2).setOnDoubleTapListener(self);
                    iA2 = api.com.google.android.material.R$id.material_textinput_timepicker;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.ViewStub.class);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).textInputStub = arg2;
                    iA2 = api.com.google.android.material.R$id.material_timepicker_mode_button;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.button.MaterialButton.class);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).modeButton = arg2;
                    iA2 = api.com.google.android.material.R$id.header_title;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    iA3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).titleResId;
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) arg2).setText(iA3);
                    block = 4; continue;
                case 2:
                    arg3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).titleText;
                    iA3 = api.android.text.TextUtils.isEmpty(arg3);
                    if (iA3 != 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).titleText;
                    ((api.android.widget.TextView) arg2).setText(arg3);
                case 4:
                    arg2 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).modeButton;
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).updateInputMode(arg2);
                    iA2 = api.com.google.android.material.R$id.material_timepicker_ok_button;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
                    arg3 = api.com.google.android.material.timepicker.MaterialTimePicker$1.$allocate();
                    ((api.com.google.android.material.timepicker.MaterialTimePicker$1) arg3).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(arg3);
                    iA3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonTextResId;
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.widget.TextView) arg2).setText(iA3);
                    block = 8; continue;
                case 6:
                    arg3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonText;
                    iA3 = api.android.text.TextUtils.isEmpty(arg3);
                    if (iA3 != 0) { block = 8; continue; }
                case 7:
                    arg3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonText;
                    ((api.android.widget.TextView) arg2).setText(arg3);
                case 8:
                    iA2 = api.com.google.android.material.R$id.material_timepicker_cancel_button;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).cancelButton = arg2;
                    arg3 = api.com.google.android.material.timepicker.MaterialTimePicker$2.$allocate();
                    ((api.com.google.android.material.timepicker.MaterialTimePicker$2) arg3).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(arg3);
                    iA2 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonTextResId;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).cancelButton;
                    ((api.android.widget.TextView) arg3).setText(iA2);
                    block = 12; continue;
                case 10:
                    arg2 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonText;
                    iA2 = api.android.text.TextUtils.isEmpty(arg2);
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    arg2 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).cancelButton;
                    arg3 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonText;
                    ((api.android.widget.TextView) arg2).setText(arg3);
                case 12:
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).updateCancelButtonVisibility();
                    arg2 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).modeButton;
                    arg3 = api.com.google.android.material.timepicker.MaterialTimePicker$3.$allocate();
                    ((api.com.google.android.material.timepicker.MaterialTimePicker$3) arg3).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(arg3);
                    return arg1;
            }
        }
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.DialogFragment) self).$parent$onDestroyView();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).activePresenter = o0;
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerClockPresenter = o0;
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerTextInputPresenter = o0;
                    o1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerView;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.timepicker.TimePickerView) o1).setOnDoubleTapListener(o0);
                    ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerView = o0;
                case 2:
                    return;
            }
        }
    }

    /** onDismiss(Landroid/content/DialogInterface;)V */
    public static void onDismiss(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).dismissListeners;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.content.DialogInterface$OnDismissListener.class);
                    ((api.android.content.DialogInterface$OnDismissListener) o1).onDismiss(arg1);
                    block = 1; continue;
                case 3:
                    ((api.androidx.fragment.app.DialogFragment) self).$parent$onDismiss(arg1);
                    return;
            }
        }
    }

    /** onDoubleTap()V */
    public static void onDoubleTap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).inputMode = i0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).modeButton;
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).updateInputMode(o0);
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).timePickerTextInputPresenter;
        ((api.com.google.android.material.timepicker.TimePickerTextInputPresenter) o0).resetChecked();
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.fragment.app.DialogFragment) self).$parent$onSaveInstanceState(arg1);
        o0 = "TIME_PICKER_TIME_MODEL";
        o1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time;
        ((api.android.os.Bundle) arg1).putParcelable(o0, o1);
        o0 = "TIME_PICKER_INPUT_MODE";
        i1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).inputMode;
        ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
        o0 = "TIME_PICKER_TITLE_RES";
        i1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).titleResId;
        ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
        o0 = "TIME_PICKER_TITLE_TEXT";
        o1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).titleText;
        ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
        o0 = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES";
        i1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonTextResId;
        ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
        o0 = "TIME_PICKER_POSITIVE_BUTTON_TEXT";
        o1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonText;
        ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
        o0 = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES";
        i1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonTextResId;
        ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
        o0 = "TIME_PICKER_NEGATIVE_BUTTON_TEXT";
        o1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonText;
        ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
        o0 = "TIME_PICKER_OVERRIDE_THEME_RES_ID";
        i1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).overrideThemeResId;
        ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).activePresenter;
                    iA2 = (arg2 instanceof api.com.google.android.material.timepicker.TimePickerTextInputPresenter ? 1 : 0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.com.google.android.material.timepicker.b.$allocate();
                    ((api.com.google.android.material.timepicker.b) arg2).$init(self);
                    l0 = 100L;
                    ((api.android.view.View) arg1).postDelayed(arg2, l0);
                case 2:
                    return;
            }
        }
    }

    /** removeOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Z */
    public static int removeOnCancelListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).cancelListeners;
        iA1 = ((api.java.util.Set) o0).remove(arg1);
        return iA1;
    }

    /** removeOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Z */
    public static int removeOnDismissListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).dismissListeners;
        iA1 = ((api.java.util.Set) o0).remove(arg1);
        return iA1;
    }

    /** removeOnNegativeButtonClickListener(Landroid/view/View$OnClickListener;)Z */
    public static int removeOnNegativeButtonClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).negativeButtonListeners;
        iA1 = ((api.java.util.Set) o0).remove(arg1);
        return iA1;
    }

    /** removeOnPositiveButtonClickListener(Landroid/view/View$OnClickListener;)Z */
    public static int removeOnPositiveButtonClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).positiveButtonListeners;
        iA1 = ((api.java.util.Set) o0).remove(arg1);
        return iA1;
    }

    /** setActivePresenter(Lcom/google/android/material/timepicker/TimePickerPresenter;)V */
    public static void setActivePresenter(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).activePresenter = arg1;
        return;
    }

    /** setCancelable(Z)V */
    public static void setCancelable(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.DialogFragment) self).$parent$setCancelable(arg1);
        ((api.com.google.android.material.timepicker.MaterialTimePicker) self).updateCancelButtonVisibility();
        return;
    }

    /** setHour(I)V */
    public static void setHour(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time;
                    ((api.com.google.android.material.timepicker.TimeModel) o0).setHour(arg1);
                    oA1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).activePresenter;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.timepicker.TimePickerPresenter) oA1).invalidate();
                case 2:
                    return;
            }
        }
    }

    /** setMinute(I)V */
    public static void setMinute(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).time;
                    ((api.com.google.android.material.timepicker.TimeModel) o0).setMinute(arg1);
                    oA1 = ((api.com.google.android.material.timepicker.MaterialTimePicker) self).activePresenter;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.timepicker.TimePickerPresenter) oA1).invalidate();
                case 2:
                    return;
            }
        }
    }
}
