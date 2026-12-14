package lowered.com.google.android.material.timepicker;

/** com.google.android.material.timepicker.ChipTextInputComboView */
public final class ChipTextInputComboView {
    /** Lcom/google/android/material/chip/Chip; */
    public Object chip;
    /** Landroid/widget/EditText; */
    public Object editText;
    /** Landroid/widget/TextView; */
    public Object label;
    /** Lcom/google/android/material/textfield/TextInputLayout; */
    public Object textInputLayout;
    /** Landroid/text/TextWatcher; */
    public Object watcher;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        arg1 = api.android.view.LayoutInflater.from(arg1);
        iA2 = api.com.google.android.material.R$layout.material_time_chip;
        arg3 = 0;
        oA3 = null;
        arg2 = ((api.android.view.LayoutInflater) arg1).inflate(iA2, self, arg3);
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.chip.Chip.class);
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip = arg2;
        o0 = "android.view.View";
        ((api.com.google.android.material.chip.Chip) arg2).setAccessibilityClassName(o0);
        i0 = api.com.google.android.material.R$layout.material_time_input;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(i0, self, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.textfield.TextInputLayout.class);
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).textInputLayout = arg1;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).getEditText();
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText = o0;
        i1 = 4;
        ((api.android.view.View) o0).setVisibility(i1);
        o1 = api.com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter.$allocate();
        i2 = 0;
        o2 = null;
        ((api.com.google.android.material.timepicker.ChipTextInputComboView$TextFormatter) o1).$init(self, o2);
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).watcher = o1;
        ((api.android.widget.TextView) o0).addTextChangedListener(o1);
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).updateHintLocales();
        ((api.android.view.ViewGroup) self).addView(arg2);
        ((api.android.view.ViewGroup) self).addView(arg1);
        iA1 = api.com.google.android.material.R$id.material_label;
        arg1 = ((api.android.view.View) self).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).label = arg1;
        iA1 = api.androidx.core.view.ViewCompat.generateViewId();
        ((api.android.view.View) o0).setId(iA1);
        arg1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).label;
        iA2 = ((api.android.view.View) o0).getId();
        api.androidx.core.view.ViewCompat.setLabelFor(arg1, iA2);
        ((api.android.view.View) o0).setSaveEnabled(arg3);
        ((api.android.view.View) o0).setLongClickable(arg3);
        return;
    }

    /** access$100(Lcom/google/android/material/timepicker/ChipTextInputComboView;Ljava/lang/CharSequence;)Ljava/lang/String; */
    public static Object access$100(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) arg1).formatText(arg2);
        return arg1;
    }

    /** access$200(Lcom/google/android/material/timepicker/ChipTextInputComboView;)Lcom/google/android/material/chip/Chip; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) arg1).chip;
        return arg1;
    }

    /** formatText(Ljava/lang/CharSequence;)Ljava/lang/String; */
    public static Object formatText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = api.com.google.android.material.timepicker.TimeModel.formatText(o0, arg1);
        return arg1;
    }

    /** updateHintLocales()V */
    public static void updateHintLocales(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        o0 = ((api.android.content.res.Resources) o0).getConfiguration();
        o0 = ((api.android.content.res.Configuration) o0).getLocales();
        o1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText;
        ((api.android.widget.TextView) o1).setImeHintLocales(o0);
        return;
    }

    /** addInputFilter(Landroid/text/InputFilter;)V */
    public static void addInputFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText;
        o0 = ((api.android.widget.TextView) o0).getFilters();
        i1 = java.lang.reflect.Array.getLength(o0);
        i1 = i1 + 1;
        o1 = api.java.util.Arrays.copyOf$2(o0, i1);
        o1 = bridge.Runtime.cast(o1, api.android.text.InputFilter[].class);
        i0 = java.lang.reflect.Array.getLength(o0);
        ((Object[]) o1)[i0] = arg1;
        arg1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText;
        ((api.android.widget.TextView) arg1).setFilters(o1);
        return;
    }

    /** getChipText()Ljava/lang/CharSequence; */
    public static Object getChipText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip;
        o0 = ((api.android.widget.TextView) o0).getText();
        return o0;
    }

    /** getTextInput()Lcom/google/android/material/textfield/TextInputLayout; */
    public static Object getTextInput(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).textInputLayout;
        return o0;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip;
        i0 = ((api.android.widget.CompoundButton) o0).isChecked();
        return i0;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$onConfigurationChanged(arg1);
        ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).updateHintLocales();
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip;
                    ((api.com.google.android.material.chip.Chip) o0).setChecked(arg1);
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = 4;
                case 3:
                    ((api.android.view.View) o0).setVisibility(i2);
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip;
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 8;
                case 5:
                    ((api.android.view.View) o0).setVisibility(i1);
                    arg1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).isChecked();
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText;
                    api.com.google.android.material.internal.ViewUtils.requestFocusAndShowKeyboard(oA1);
                case 7:
                    return;
            }
        }
    }

    /** setChipDelegate(Landroidx/core/view/AccessibilityDelegateCompat;)V */
    public static void setChipDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip;
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(o0, arg1);
        return;
    }

    /** setCursorVisible(Z)V */
    public static void setCursorVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText;
        ((api.android.widget.TextView) o0).setCursorVisible(arg1);
        return;
    }

    /** setHelperText(Ljava/lang/CharSequence;)V */
    public static void setHelperText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).label;
        ((api.android.widget.TextView) o0).setText(arg1);
        return;
    }

    /** setOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip;
        ((api.android.view.View) o0).setOnClickListener(arg1);
        return;
    }

    /** setTag(ILjava/lang/Object;)V */
    public static void setTag(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip;
        ((api.android.view.View) o0).setTag(arg1, arg2);
        return;
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).formatText(arg1);
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText;
                    o1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).watcher;
                    ((api.android.widget.TextView) o0).removeTextChangedListener(o1);
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    arg1 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).editText;
                    o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).watcher;
                    ((api.android.widget.TextView) arg1).addTextChangedListener(o0);
                case 2:
                    return;
            }
        }
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ChipTextInputComboView) self).chip;
        ((api.android.widget.CompoundButton) o0).toggle();
        return;
    }
}
