package lowered.com.google.android.material.datepicker;

/** MaterialDatePicker.java (com.google.android.material.datepicker.MaterialDatePicker) */
public final class MaterialDatePicker {
    public static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
    /** Ljava/lang/Object; */
    public static Object CANCEL_BUTTON_TAG;
    /** Ljava/lang/Object; */
    public static Object CONFIRM_BUTTON_TAG;
    public static final String DATE_SELECTOR_KEY = "DATE_SELECTOR_KEY";
    public static final String DAY_VIEW_DECORATOR_KEY = "DAY_VIEW_DECORATOR_KEY";
    public static final int INPUT_MODE_CALENDAR = 0;
    public static final String INPUT_MODE_KEY = "INPUT_MODE_KEY";
    public static final int INPUT_MODE_TEXT = 1;
    public static final String NEGATIVE_BUTTON_TEXT_KEY = "NEGATIVE_BUTTON_TEXT_KEY";
    public static final String NEGATIVE_BUTTON_TEXT_RES_ID_KEY = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY";
    public static final String OVERRIDE_THEME_RES_ID = "OVERRIDE_THEME_RES_ID";
    public static final String POSITIVE_BUTTON_TEXT_KEY = "POSITIVE_BUTTON_TEXT_KEY";
    public static final String POSITIVE_BUTTON_TEXT_RES_ID_KEY = "POSITIVE_BUTTON_TEXT_RES_ID_KEY";
    public static final String TITLE_TEXT_KEY = "TITLE_TEXT_KEY";
    public static final String TITLE_TEXT_RES_ID_KEY = "TITLE_TEXT_RES_ID_KEY";
    /** Ljava/lang/Object; */
    public static Object TOGGLE_BUTTON_TAG;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object background;
    /** Lcom/google/android/material/datepicker/MaterialCalendar; */
    public Object calendar;
    /** Lcom/google/android/material/datepicker/CalendarConstraints; */
    public Object calendarConstraints;
    /** Landroid/widget/Button; */
    public Object confirmButton;
    /** Lcom/google/android/material/datepicker/DateSelector; */
    public Object dateSelector;
    /** Lcom/google/android/material/datepicker/DayViewDecorator; */
    public Object dayViewDecorator;
    public boolean edgeToEdgeEnabled;
    /** Ljava/lang/CharSequence; */
    public Object fullTitleText;
    public boolean fullscreen;
    /** Landroid/widget/TextView; */
    public Object headerSelectionText;
    /** Landroid/widget/TextView; */
    public Object headerTitleTextView;
    /** Lcom/google/android/material/internal/CheckableImageButton; */
    public Object headerToggleButton;
    public int inputMode;
    /** Ljava/lang/CharSequence; */
    public Object negativeButtonText;
    public int negativeButtonTextResId;
    /** Ljava/util/LinkedHashSet; */
    public Object onCancelListeners;
    /** Ljava/util/LinkedHashSet; */
    public Object onDismissListeners;
    /** Ljava/util/LinkedHashSet; */
    public Object onNegativeButtonClickListeners;
    /** Ljava/util/LinkedHashSet; */
    public Object onPositiveButtonClickListeners;
    public int overrideThemeResId;
    /** Lcom/google/android/material/datepicker/PickerFragment; */
    public Object pickerFragment;
    /** Ljava/lang/CharSequence; */
    public Object positiveButtonText;
    public int positiveButtonTextResId;
    /** Ljava/lang/CharSequence; */
    public Object singleLineTitleText;
    /** Ljava/lang/CharSequence; */
    public Object titleText;
    public int titleTextResId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "CONFIRM_BUTTON_TAG";
        api.com.google.android.material.datepicker.MaterialDatePicker.CONFIRM_BUTTON_TAG = o0;
        o0 = "CANCEL_BUTTON_TAG";
        api.com.google.android.material.datepicker.MaterialDatePicker.CANCEL_BUTTON_TAG = o0;
        o0 = "TOGGLE_BUTTON_TAG";
        api.com.google.android.material.datepicker.MaterialDatePicker.TOGGLE_BUTTON_TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.DialogFragment) self).$init();
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onPositiveButtonClickListeners = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onNegativeButtonClickListeners = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onCancelListeners = o0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onDismissListeners = o0;
        return;
    }

    /** access$000(Lcom/google/android/material/datepicker/MaterialDatePicker;)Ljava/util/LinkedHashSet; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) arg1).onPositiveButtonClickListeners;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/datepicker/MaterialDatePicker;)Lcom/google/android/material/datepicker/DateSelector; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) arg1).getDateSelector();
        return arg1;
    }

    /** access$200(Lcom/google/android/material/datepicker/MaterialDatePicker;)Ljava/util/LinkedHashSet; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) arg1).onNegativeButtonClickListeners;
        return arg1;
    }

    /** access$300(Lcom/google/android/material/datepicker/MaterialDatePicker;)Landroid/widget/Button; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) arg1).confirmButton;
        return arg1;
    }

    /** access$400(Lcom/google/android/material/datepicker/MaterialDatePicker;)Lcom/google/android/material/internal/CheckableImageButton; */
    public static Object access$400(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) arg1).headerToggleButton;
        return arg1;
    }

    /** access$500(Lcom/google/android/material/datepicker/MaterialDatePicker;Lcom/google/android/material/internal/CheckableImageButton;)V */
    public static void access$500(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialDatePicker) arg1).updateToggleContentDescription(arg2);
        return;
    }

    /** access$600(Lcom/google/android/material/datepicker/MaterialDatePicker;)V */
    public static void access$600(Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialDatePicker) arg1).startPickerFragment();
        return;
    }

    /** createHeaderToggleDrawable(Landroid/content/Context;)Landroid/graphics/drawable/Drawable; */
    public static Object createHeaderToggleDrawable(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.graphics.drawable.StateListDrawable.$allocate();
        ((api.android.graphics.drawable.StateListDrawable) o0).$init();
        i1 = 0x10100a0;
        o1 = new int[] {i1};
        i2 = api.com.google.android.material.R$drawable.material_ic_calendar_black_24dp;
        o2 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(arg1, i2);
        ((api.android.graphics.drawable.StateListDrawable) o0).addState(o1, o2);
        i1 = 0;
        o1 = null;
        o1 = new int[i1];
        i2 = api.com.google.android.material.R$drawable.material_ic_edit_black_24dp;
        arg1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(arg1, i2);
        ((api.android.graphics.drawable.StateListDrawable) o0).addState(o1, arg1);
        return o0;
    }

    /** enableEdgeToEdgeIfNeeded(Landroid/view/Window;)V */
    public static void enableEdgeToEdgeIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).edgeToEdgeEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).requireView();
                    i1 = api.com.google.android.material.R$id.fullscreen_header;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = api.com.google.android.material.internal.ViewUtils.getBackgroundColor(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    api.com.google.android.material.internal.EdgeToEdgeUtils.applyEdgeToEdge(arg1, i3, o1, o2);
                    iA1 = ((api.android.view.View) o0).getPaddingTop();
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    i1 = ((api.android.view.ViewGroup$LayoutParams) o1).height;
                    o2 = api.com.google.android.material.datepicker.MaterialDatePicker$4.$allocate();
                    ((api.com.google.android.material.datepicker.MaterialDatePicker$4) o2).$init(self, i1, o0, iA1);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o2);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).edgeToEdgeEnabled = i3;
                    return;
            }
        }
    }

    /** getDateSelector()Lcom/google/android/material/datepicker/DateSelector; */
    public static Object getDateSelector(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).dateSelector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    o1 = "DATE_SELECTOR_KEY";
                    o0 = ((api.android.os.Bundle) o0).getParcelable(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.datepicker.DateSelector.class);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).dateSelector = o0;
                case 2:
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).dateSelector;
                    return o0;
            }
        }
    }

    /** getFirstLineBySeparator(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object getFirstLineBySeparator(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.java.lang.String.valueOf(arg1);
                    o1 = "\n";
                    o0 = api.android.text.TextUtils.split(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    if (i1 <= i2) { block = 3; continue; }
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = ((Object[]) o0)[iA0];
                case 3:
                    return arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getHeaderContentDescription()Ljava/lang/String; */
    public static Object getHeaderContentDescription(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getDateSelector();
        o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
        o0 = ((api.com.google.android.material.datepicker.DateSelector) o0).getSelectionContentDescription(o1);
        return o0;
    }

    /** getPaddedPickerWidth(Landroid/content/Context;)I */
    public static int getPaddedPickerWidth(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        arg1 = ((api.android.content.Context) arg1).getResources();
        i0 = api.com.google.android.material.R$dimen.mtrl_calendar_content_padding;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelOffset(i0);
        o1 = api.com.google.android.material.datepicker.Month.current();
        i1 = ((api.com.google.android.material.datepicker.Month) o1).daysInWeek;
        i2 = api.com.google.android.material.R$dimen.mtrl_calendar_day_width;
        i2 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i2);
        i3 = api.com.google.android.material.R$dimen.mtrl_calendar_month_horizontal_padding;
        iA0 = ((api.android.content.res.Resources) arg1).getDimensionPixelOffset(i3);
        i0 = i0 * 2;
        i2 = i2 * i1;
        i0 = i0 + i2;
        i1 = i1 + -1;
        i1 = i1 * iA0;
        i0 = i0 + i1;
        return i0;
    }

    /** getThemeResId(Landroid/content/Context;)I */
    public static int getThemeResId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).overrideThemeResId;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getDateSelector();
                    iA1 = ((api.com.google.android.material.datepicker.DateSelector) o0).getDefaultThemeResId(arg1);
                    return iA1;
            }
        }
    }

    /** initHeaderToggle(Landroid/content/Context;)V */
    public static void initHeaderToggle(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton;
                    o1 = api.com.google.android.material.datepicker.MaterialDatePicker.TOGGLE_BUTTON_TAG;
                    ((api.android.view.View) o0).setTag(o1);
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton;
                    arg1 = api.com.google.android.material.datepicker.MaterialDatePicker.createHeaderToggleDrawable(arg1);
                    ((api.androidx.appcompat.widget.AppCompatImageButton) o0).setImageDrawable(arg1);
                    arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton;
                    i0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).inputMode;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.com.google.android.material.internal.CheckableImageButton) arg1).setChecked(i0);
                    arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton;
                    i0 = 0;
                    o0 = null;
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, o0);
                    arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton;
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).updateToggleContentDescription(arg1);
                    arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton;
                    o0 = api.com.google.android.material.datepicker.MaterialDatePicker$6.$allocate();
                    ((api.com.google.android.material.datepicker.MaterialDatePicker$6) o0).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** isFullscreen(Landroid/content/Context;)Z */
    public static int isFullscreen(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = 0x101020d;
        iA0 = api.com.google.android.material.datepicker.MaterialDatePicker.readMaterialCalendarStyleBoolean(arg1, i0);
        return iA0;
    }

    /** isLandscape()Z */
    public static int isLandscape(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i0 = ((api.android.content.res.Configuration) o0).orientation;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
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

    /** isNestedScrollable(Landroid/content/Context;)Z */
    public static int isNestedScrollable(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = api.com.google.android.material.R$attr.nestedScrollable;
        iA0 = api.com.google.android.material.datepicker.MaterialDatePicker.readMaterialCalendarStyleBoolean(arg1, i0);
        return iA0;
    }

    /** newInstance(Lcom/google/android/material/datepicker/MaterialDatePicker$Builder;)Lcom/google/android/material/datepicker/MaterialDatePicker; */
    public static Object newInstance(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        o0 = api.com.google.android.material.datepicker.MaterialDatePicker.$allocate();
        ((api.com.google.android.material.datepicker.MaterialDatePicker) o0).$init();
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        i2 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).overrideThemeResId;
        o3 = "OVERRIDE_THEME_RES_ID";
        ((api.android.os.BaseBundle) o1).putInt(o3, i2);
        o2 = "DATE_SELECTOR_KEY";
        o3 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).dateSelector;
        ((api.android.os.Bundle) o1).putParcelable(o2, o3);
        o2 = "CALENDAR_CONSTRAINTS_KEY";
        o3 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).calendarConstraints;
        ((api.android.os.Bundle) o1).putParcelable(o2, o3);
        o2 = "DAY_VIEW_DECORATOR_KEY";
        o3 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).dayViewDecorator;
        ((api.android.os.Bundle) o1).putParcelable(o2, o3);
        o2 = "TITLE_TEXT_RES_ID_KEY";
        i3 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).titleTextResId;
        ((api.android.os.BaseBundle) o1).putInt(o2, i3);
        o2 = "TITLE_TEXT_KEY";
        o3 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).titleText;
        ((api.android.os.Bundle) o1).putCharSequence(o2, o3);
        o2 = "INPUT_MODE_KEY";
        i3 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).inputMode;
        ((api.android.os.BaseBundle) o1).putInt(o2, i3);
        o2 = "POSITIVE_BUTTON_TEXT_RES_ID_KEY";
        i3 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).positiveButtonTextResId;
        ((api.android.os.BaseBundle) o1).putInt(o2, i3);
        o2 = "POSITIVE_BUTTON_TEXT_KEY";
        o3 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).positiveButtonText;
        ((api.android.os.Bundle) o1).putCharSequence(o2, o3);
        o2 = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY";
        i3 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).negativeButtonTextResId;
        ((api.android.os.BaseBundle) o1).putInt(o2, i3);
        o2 = "NEGATIVE_BUTTON_TEXT_KEY";
        arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker$Builder) arg1).negativeButtonText;
        ((api.android.os.Bundle) o1).putCharSequence(o2, arg1);
        ((api.androidx.fragment.app.Fragment) o0).setArguments(o1);
        return o0;
    }

    /** readMaterialCalendarStyleBoolean(Landroid/content/Context;I)Z */
    public static int readMaterialCalendarStyleBoolean(Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialCalendarStyle;
        o1 = api.com.google.android.material.datepicker.MaterialCalendar.class;
        o1 = ((api.java.lang.Class) o1).getCanonicalName();
        i0 = api.com.google.android.material.resources.MaterialAttributes.resolveOrThrow(arg1, i0, o1);
        oA1 = new int[] {arg2};
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(i0, oA1);
        arg2 = 0;
        oA1 = null;
        arg2 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, arg2);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return arg2;
    }

    /** startPickerFragment()V */
    public static void startPickerFragment(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    i0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getThemeResId(o0);
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getDateSelector();
                    o2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).calendarConstraints;
                    o3 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).dayViewDecorator;
                    o1 = api.com.google.android.material.datepicker.MaterialCalendar.newInstance(o1, i0, o2, o3);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).calendar = o1;
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton;
                    i1 = ((api.com.google.android.material.internal.CheckableImageButton) o1).isChecked();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getDateSelector();
                    o3 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).calendarConstraints;
                    o0 = api.com.google.android.material.datepicker.MaterialTextInputPicker.newInstance(o2, i0, o3);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).calendar;
                case 3:
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).pickerFragment = o0;
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).updateTitle(i1);
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getHeaderText();
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).updateHeader(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    i1 = api.com.google.android.material.R$id.mtrl_calendar_frame;
                    o2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).pickerFragment;
                    ((api.androidx.fragment.app.FragmentTransaction) o0).replace(i1, o2);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commitNow();
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).pickerFragment;
                    o1 = api.com.google.android.material.datepicker.MaterialDatePicker$5.$allocate();
                    ((api.com.google.android.material.datepicker.MaterialDatePicker$5) o1).$init(self);
                    ((api.com.google.android.material.datepicker.PickerFragment) o0).addOnSelectionChangedListener(o1);
                    return;
            }
        }
    }

    /** thisMonthInUtcMilliseconds()J */
    public static long thisMonthInUtcMilliseconds() throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = api.com.google.android.material.datepicker.Month.current();
        l0 = ((api.com.google.android.material.datepicker.Month) o0).timeInMillis;
        return l0;
    }

    /** todayInUtcMilliseconds()J */
    public static long todayInUtcMilliseconds() throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = api.com.google.android.material.datepicker.UtcDates.getTodayCalendar();
        l0 = ((api.java.util.Calendar) o0).getTimeInMillis();
        return l0;
    }

    /** updateTitle(Z)V */
    public static void updateTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerTitleTextView;
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).isLandscape();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).singleLineTitleText;
                    block = 4; continue;
                case 3:
                    oA1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).fullTitleText;
                case 4:
                    ((api.android.widget.TextView) o0).setText(oA1);
                    return;
            }
        }
    }

    /** updateToggleContentDescription(Lcom/google/android/material/internal/CheckableImageButton;)V */
    public static void updateToggleContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton;
                    i0 = ((api.com.google.android.material.internal.CheckableImageButton) o0).isChecked();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    i0 = api.com.google.android.material.R$string.mtrl_picker_toggle_to_calendar_input_mode;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    i0 = api.com.google.android.material.R$string.mtrl_picker_toggle_to_text_input_mode;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                case 3:
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton;
                    ((api.android.view.View) o0).setContentDescription(arg1);
                    return;
            }
        }
    }

    /** addOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Z */
    public static int addOnCancelListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onCancelListeners;
        iA1 = ((api.java.util.AbstractCollection) o0).add(arg1);
        return iA1;
    }

    /** addOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Z */
    public static int addOnDismissListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onDismissListeners;
        iA1 = ((api.java.util.AbstractCollection) o0).add(arg1);
        return iA1;
    }

    /** addOnNegativeButtonClickListener(Landroid/view/View$OnClickListener;)Z */
    public static int addOnNegativeButtonClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onNegativeButtonClickListeners;
        iA1 = ((api.java.util.AbstractCollection) o0).add(arg1);
        return iA1;
    }

    /** addOnPositiveButtonClickListener(Lcom/google/android/material/datepicker/MaterialPickerOnPositiveButtonClickListener;)Z */
    public static int addOnPositiveButtonClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onPositiveButtonClickListeners;
        iA1 = ((api.java.util.AbstractCollection) o0).add(arg1);
        return iA1;
    }

    /** clearOnCancelListeners()V */
    public static void clearOnCancelListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onCancelListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** clearOnDismissListeners()V */
    public static void clearOnDismissListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onDismissListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** clearOnNegativeButtonClickListeners()V */
    public static void clearOnNegativeButtonClickListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onNegativeButtonClickListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** clearOnPositiveButtonClickListeners()V */
    public static void clearOnPositiveButtonClickListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onPositiveButtonClickListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** getHeaderText()Ljava/lang/String; */
    public static Object getHeaderText(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getDateSelector();
        o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
        o0 = ((api.com.google.android.material.datepicker.DateSelector) o0).getSelectionDisplayString(o1);
        return o0;
    }

    /** getSelection()Ljava/lang/Object; */
    public static Object getSelection(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getDateSelector();
        o0 = ((api.com.google.android.material.datepicker.DateSelector) o0).getSelection();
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
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onCancelListeners;
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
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
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.DialogFragment) self).$parent$onCreate(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                case 2:
                    o0 = "OVERRIDE_THEME_RES_ID";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).overrideThemeResId = i0;
                    o0 = "DATE_SELECTOR_KEY";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.datepicker.DateSelector.class);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).dateSelector = o0;
                    o0 = "CALENDAR_CONSTRAINTS_KEY";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.datepicker.CalendarConstraints.class);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).calendarConstraints = o0;
                    o0 = "DAY_VIEW_DECORATOR_KEY";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.datepicker.DayViewDecorator.class);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).dayViewDecorator = o0;
                    o0 = "TITLE_TEXT_RES_ID_KEY";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).titleTextResId = i0;
                    o0 = "TITLE_TEXT_KEY";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).titleText = o0;
                    o0 = "INPUT_MODE_KEY";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).inputMode = i0;
                    o0 = "POSITIVE_BUTTON_TEXT_RES_ID_KEY";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).positiveButtonTextResId = i0;
                    o0 = "POSITIVE_BUTTON_TEXT_KEY";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).positiveButtonText = o0;
                    o0 = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).negativeButtonTextResId = i0;
                    o0 = "NEGATIVE_BUTTON_TEXT_KEY";
                    arg1 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).negativeButtonText = arg1;
                    arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).titleText;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    i0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).titleTextResId;
                    arg1 = ((api.android.content.res.Resources) arg1).getText(i0);
                case 5:
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).fullTitleText = arg1;
                    arg1 = api.com.google.android.material.datepicker.MaterialDatePicker.getFirstLineBySeparator(arg1);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).singleLineTitleText = arg1;
                    return;
            }
        }
    }

    /** onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog; */
    public static Object onCreateDialog(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        arg1 = api.android.app.Dialog.$allocate();
        o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
        o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
        i1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getThemeResId(o1);
        ((api.android.app.Dialog) arg1).$init(o0, i1);
        o0 = ((api.android.app.Dialog) arg1).getContext();
        i1 = api.com.google.android.material.datepicker.MaterialDatePicker.isFullscreen(o0);
        ((api.com.google.android.material.datepicker.MaterialDatePicker) self).fullscreen = i1;
        i1 = api.com.google.android.material.R$attr.colorSurface;
        o2 = api.com.google.android.material.datepicker.MaterialDatePicker.class;
        o2 = ((api.java.lang.Class) o2).getCanonicalName();
        i1 = api.com.google.android.material.resources.MaterialAttributes.resolveOrThrow(o0, i1, o2);
        o2 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        i3 = api.com.google.android.material.R$attr.materialCalendarStyle;
        i4 = api.com.google.android.material.R$style.Widget_MaterialComponents_MaterialCalendar;
        i5 = 0;
        o5 = null;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o2).$init(o0, o5, i3, i4);
        ((api.com.google.android.material.datepicker.MaterialDatePicker) self).background = o2;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o2).initializeElevationOverlay(o0);
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).background;
        o1 = api.android.content.res.ColorStateList.valueOf(i1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(o1);
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).background;
        o1 = ((api.android.app.Dialog) arg1).getWindow();
        o1 = ((api.android.view.Window) o1).getDecorView();
        i1 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(o1));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(i1));
        return arg1;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).fullscreen;
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    iA3 = api.com.google.android.material.R$layout.mtrl_picker_fullscreen;
                    block = 3; continue;
                case 2:
                    iA3 = api.com.google.android.material.R$layout.mtrl_picker_dialog;
                case 3:
                    arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2);
                    arg2 = ((api.android.view.View) arg1).getContext();
                    arg3 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).dayViewDecorator;
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.datepicker.DayViewDecorator) arg3).initialize(arg2);
                case 5:
                    iA3 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).fullscreen;
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    iA3 = api.com.google.android.material.R$id.mtrl_calendar_frame;
                    arg3 = ((api.android.view.View) arg1).findViewById(iA3);
                    o0 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i1 = api.com.google.android.material.datepicker.MaterialDatePicker.getPaddedPickerWidth(arg2);
                    i2 = -2;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).$init(i1, i2);
                    ((api.android.view.View) arg3).setLayoutParams(o0);
                    block = 8; continue;
                case 7:
                    iA3 = api.com.google.android.material.R$id.mtrl_calendar_main_pane;
                    arg3 = ((api.android.view.View) arg1).findViewById(iA3);
                    o0 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i1 = api.com.google.android.material.datepicker.MaterialDatePicker.getPaddedPickerWidth(arg2);
                    i2 = -1;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).$init(i1, i2);
                    ((api.android.view.View) arg3).setLayoutParams(o0);
                case 8:
                    iA3 = api.com.google.android.material.R$id.mtrl_picker_header_selection_text;
                    arg3 = ((api.android.view.View) arg1).findViewById(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerSelectionText = arg3;
                    i0 = 1;
                    api.androidx.core.view.ViewCompat.setAccessibilityLiveRegion(arg3, i0);
                    iA3 = api.com.google.android.material.R$id.mtrl_picker_header_toggle;
                    arg3 = ((api.android.view.View) arg1).findViewById(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.android.material.internal.CheckableImageButton.class);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerToggleButton = arg3;
                    iA3 = api.com.google.android.material.R$id.mtrl_picker_title_text;
                    arg3 = ((api.android.view.View) arg1).findViewById(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerTitleTextView = arg3;
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).initHeaderToggle(arg2);
                    iA2 = api.com.google.android.material.R$id.confirm_button;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).confirmButton = arg2;
                    arg2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getDateSelector();
                    iA2 = ((api.com.google.android.material.datepicker.DateSelector) arg2).isSelectionComplete();
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).confirmButton;
                    ((api.android.view.View) arg2).setEnabled(i0);
                    block = 11; continue;
                case 10:
                    arg2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).confirmButton;
                    iA3 = 0;
                    arg3 = null;
                    ((api.android.view.View) arg2).setEnabled(iA3);
                case 11:
                    arg2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).confirmButton;
                    arg3 = api.com.google.android.material.datepicker.MaterialDatePicker.CONFIRM_BUTTON_TAG;
                    ((api.android.view.View) arg2).setTag(arg3);
                    arg2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).positiveButtonText;
                    if (arg2 == null) { block = 13; continue; }
                case 12:
                    arg3 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).confirmButton;
                    ((api.android.widget.TextView) arg3).setText(arg2);
                    block = 15; continue;
                case 13:
                    iA2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).positiveButtonTextResId;
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    arg3 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).confirmButton;
                    ((api.android.widget.TextView) arg3).setText(iA2);
                case 15:
                    arg2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).confirmButton;
                    arg3 = api.com.google.android.material.datepicker.MaterialDatePicker$1.$allocate();
                    ((api.com.google.android.material.datepicker.MaterialDatePicker$1) arg3).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(arg3);
                    arg2 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).confirmButton;
                    arg3 = api.com.google.android.material.datepicker.MaterialDatePicker$2.$allocate();
                    ((api.com.google.android.material.datepicker.MaterialDatePicker$2) arg3).$init(self);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg2, arg3);
                    iA2 = api.com.google.android.material.R$id.cancel_button;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
                    arg3 = api.com.google.android.material.datepicker.MaterialDatePicker.CANCEL_BUTTON_TAG;
                    ((api.android.view.View) arg2).setTag(arg3);
                    arg3 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).negativeButtonText;
                    if (arg3 == null) { block = 17; continue; }
                case 16:
                    ((api.android.widget.TextView) arg2).setText(arg3);
                    block = 19; continue;
                case 17:
                    iA3 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).negativeButtonTextResId;
                    if (iA3 == 0) { block = 19; continue; }
                case 18:
                    ((api.android.widget.TextView) arg2).setText(iA3);
                case 19:
                    arg3 = api.com.google.android.material.datepicker.MaterialDatePicker$3.$allocate();
                    ((api.com.google.android.material.datepicker.MaterialDatePicker$3) arg3).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(arg3);
                    return arg1;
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
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onDismissListeners;
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.content.DialogInterface$OnDismissListener.class);
                    ((api.android.content.DialogInterface$OnDismissListener) o1).onDismiss(arg1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 5:
                    ((api.androidx.fragment.app.DialogFragment) self).$parent$onDismiss(arg1);
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.DialogFragment) self).$parent$onSaveInstanceState(arg1);
                    o0 = "OVERRIDE_THEME_RES_ID";
                    i1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).overrideThemeResId;
                    ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
                    o0 = "DATE_SELECTOR_KEY";
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).dateSelector;
                    ((api.android.os.Bundle) arg1).putParcelable(o0, o1);
                    o0 = api.com.google.android.material.datepicker.CalendarConstraints$Builder.$allocate();
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).calendarConstraints;
                    ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) o0).$init(o1);
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).calendar;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.google.android.material.datepicker.MaterialCalendar) o1).getCurrentMonth();
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    l1 = ((api.com.google.android.material.datepicker.Month) o1).timeInMillis;
                    ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) o0).setOpenAt(l1);
                case 5:
                    o1 = "CALENDAR_CONSTRAINTS_KEY";
                    o0 = ((api.com.google.android.material.datepicker.CalendarConstraints$Builder) o0).build();
                    ((api.android.os.Bundle) arg1).putParcelable(o1, o0);
                    o0 = "DAY_VIEW_DECORATOR_KEY";
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).dayViewDecorator;
                    ((api.android.os.Bundle) arg1).putParcelable(o0, o1);
                    o0 = "TITLE_TEXT_RES_ID_KEY";
                    i1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).titleTextResId;
                    ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
                    o0 = "TITLE_TEXT_KEY";
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).titleText;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                    o0 = "POSITIVE_BUTTON_TEXT_RES_ID_KEY";
                    i1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).positiveButtonTextResId;
                    ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
                    o0 = "POSITIVE_BUTTON_TEXT_KEY";
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).positiveButtonText;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                    o0 = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY";
                    i1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).negativeButtonTextResId;
                    ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
                    o0 = "NEGATIVE_BUTTON_TEXT_KEY";
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).negativeButtonText;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                    return;
            }
        }
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.DialogFragment) self).$parent$onStart();
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).requireDialog();
                    o0 = ((api.android.app.Dialog) o0).getWindow();
                    i1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).fullscreen;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = -1;
                    ((api.android.view.Window) o0).setLayout(i1, i1);
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).background;
                    ((api.android.view.Window) o0).setBackgroundDrawable(o1);
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).enableEdgeToEdgeIfNeeded(o0);
                    block = 3; continue;
                case 2:
                    i1 = -2;
                    ((api.android.view.Window) o0).setLayout(i1, i1);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getResources();
                    i2 = api.com.google.android.material.R$dimen.mtrl_calendar_dialog_background_inset;
                    i8 = ((api.android.content.res.Resources) o1).getDimensionPixelOffset(i2);
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init(i8, i8, i8, i8);
                    o2 = api.android.graphics.drawable.InsetDrawable.$allocate();
                    o4 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).background;
                    o3 = o2;
                    i5 = i8;
                    i6 = i8;
                    i7 = i8;
                    ((api.android.graphics.drawable.InsetDrawable) o3).$init(o4, i5, i6, i7, i8);
                    ((api.android.view.Window) o0).setBackgroundDrawable(o2);
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o2 = api.com.google.android.material.dialog.InsetDialogOnTouchListener.$allocate();
                    o3 = ((api.androidx.fragment.app.DialogFragment) self).requireDialog();
                    ((api.com.google.android.material.dialog.InsetDialogOnTouchListener) o2).$init(o3, o1);
                    ((api.android.view.View) o0).setOnTouchListener(o2);
                case 3:
                    ((api.com.google.android.material.datepicker.MaterialDatePicker) self).startPickerFragment();
                    return;
            }
        }
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).pickerFragment;
        ((api.com.google.android.material.datepicker.PickerFragment) o0).clearOnSelectionChangedListeners();
        ((api.androidx.fragment.app.DialogFragment) self).$parent$onStop();
        return;
    }

    /** removeOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Z */
    public static int removeOnCancelListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onCancelListeners;
        iA1 = ((api.java.util.AbstractCollection) o0).remove(arg1);
        return iA1;
    }

    /** removeOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Z */
    public static int removeOnDismissListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onDismissListeners;
        iA1 = ((api.java.util.AbstractCollection) o0).remove(arg1);
        return iA1;
    }

    /** removeOnNegativeButtonClickListener(Landroid/view/View$OnClickListener;)Z */
    public static int removeOnNegativeButtonClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onNegativeButtonClickListeners;
        iA1 = ((api.java.util.AbstractCollection) o0).remove(arg1);
        return iA1;
    }

    /** removeOnPositiveButtonClickListener(Lcom/google/android/material/datepicker/MaterialPickerOnPositiveButtonClickListener;)Z */
    public static int removeOnPositiveButtonClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).onPositiveButtonClickListeners;
        iA1 = ((api.java.util.AbstractCollection) o0).remove(arg1);
        return iA1;
    }

    /** updateHeader(Ljava/lang/String;)V */
    public static void updateHeader(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerSelectionText;
        o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).getHeaderContentDescription();
        ((api.android.view.View) o0).setContentDescription(o1);
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) self).headerSelectionText;
        ((api.android.widget.TextView) o0).setText(arg1);
        return;
    }
}
