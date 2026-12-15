package lowered.com.google.android.material.timepicker;

/** TimePickerView.java (com.google.android.material.timepicker.TimePickerView) */
public final class TimePickerView {
    public static final String GENERIC_VIEW_ACCESSIBILITY_CLASS_NAME = "android.view.View";
    /** Lcom/google/android/material/timepicker/ClockFaceView; */
    public Object clockFace;
    /** Lcom/google/android/material/timepicker/ClockHandView; */
    public Object clockHandView;
    /** Lcom/google/android/material/chip/Chip; */
    public Object hourView;
    /** Lcom/google/android/material/chip/Chip; */
    public Object minuteView;
    /** Lcom/google/android/material/timepicker/TimePickerView$OnDoubleTapListener; */
    public Object onDoubleTapListener;
    /** Lcom/google/android/material/timepicker/TimePickerView$OnPeriodChangeListener; */
    public Object onPeriodChangeListener;
    /** Lcom/google/android/material/timepicker/TimePickerView$OnSelectionChange; */
    public Object onSelectionChangeListener;
    /** Landroid/view/View$OnClickListener; */
    public Object selectionListener;
    /** Lcom/google/android/material/button/MaterialButtonToggleGroup; */
    public Object toggle;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.TimePickerView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.TimePickerView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$init(arg1, arg2, arg3);
        arg2 = api.com.google.android.material.timepicker.TimePickerView$1.$allocate();
        ((api.com.google.android.material.timepicker.TimePickerView$1) arg2).$init(self);
        ((api.com.google.android.material.timepicker.TimePickerView) self).selectionListener = arg2;
        arg1 = api.android.view.LayoutInflater.from(arg1);
        iA2 = api.com.google.android.material.R$layout.material_timepicker;
        ((api.android.view.LayoutInflater) arg1).inflate(iA2, self);
        iA1 = api.com.google.android.material.R$id.material_clock_face;
        arg1 = ((api.android.view.View) self).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.timepicker.ClockFaceView.class);
        ((api.com.google.android.material.timepicker.TimePickerView) self).clockFace = arg1;
        iA1 = api.com.google.android.material.R$id.material_clock_period_toggle;
        arg1 = ((api.android.view.View) self).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.button.MaterialButtonToggleGroup.class);
        ((api.com.google.android.material.timepicker.TimePickerView) self).toggle = arg1;
        arg2 = api.com.google.android.material.timepicker.e.$allocate();
        ((api.com.google.android.material.timepicker.e) arg2).$init(self);
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) arg1).addOnButtonCheckedListener(arg2);
        iA1 = api.com.google.android.material.R$id.material_minute_tv;
        arg1 = ((api.android.view.View) self).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.chip.Chip.class);
        ((api.com.google.android.material.timepicker.TimePickerView) self).minuteView = arg1;
        iA1 = api.com.google.android.material.R$id.material_hour_tv;
        arg1 = ((api.android.view.View) self).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.chip.Chip.class);
        ((api.com.google.android.material.timepicker.TimePickerView) self).hourView = arg1;
        iA1 = api.com.google.android.material.R$id.material_clock_hand;
        arg1 = ((api.android.view.View) self).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.timepicker.ClockHandView.class);
        ((api.com.google.android.material.timepicker.TimePickerView) self).clockHandView = arg1;
        ((api.com.google.android.material.timepicker.TimePickerView) self).setupDoubleTap();
        ((api.com.google.android.material.timepicker.TimePickerView) self).setUpDisplay();
        return;
    }

    /** a(Lcom/google/android/material/timepicker/TimePickerView;Lcom/google/android/material/button/MaterialButtonToggleGroup;IZ)V */
    public static void a(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.com.google.android.material.timepicker.TimePickerView) arg1).lambda$new$0(arg2, arg3, arg4);
        return;
    }

    /** access$000(Lcom/google/android/material/timepicker/TimePickerView;)Lcom/google/android/material/timepicker/TimePickerView$OnSelectionChange; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.TimePickerView) arg1).onSelectionChangeListener;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/timepicker/TimePickerView;)Lcom/google/android/material/timepicker/TimePickerView$OnDoubleTapListener; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.TimePickerView) arg1).onDoubleTapListener;
        return arg1;
    }

    /** lambda$new$0(Lcom/google/android/material/button/MaterialButtonToggleGroup;IZ)V */
    public static void lambda$new$0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.google.android.material.timepicker.TimePickerView) self).onPeriodChangeListener;
                    if (arg1 == null) { block = 7; continue; }
                case 3:
                    arg3 = api.com.google.android.material.R$id.material_clock_period_pm_button;
                    if (arg2 != arg3) { block = 5; continue; }
                case 4:
                    arg2 = 1;
                    block = 6; continue;
                case 5:
                    arg2 = 0;
                    oA2 = null;
                case 6:
                    ((api.com.google.android.material.timepicker.TimePickerView$OnPeriodChangeListener) arg1).onPeriodChange(arg2);
                case 7:
                    return;
            }
        }
    }

    /** setUpDisplay()V */
    public static void setUpDisplay(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).minuteView;
        i1 = api.com.google.android.material.R$id.selection_type;
        i2 = 12;
        o2 = api.java.lang.Integer.valueOf(i2);
        ((api.android.view.View) o0).setTag(i1, o2);
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).hourView;
        i1 = api.com.google.android.material.R$id.selection_type;
        i2 = 10;
        o2 = api.java.lang.Integer.valueOf(i2);
        ((api.android.view.View) o0).setTag(i1, o2);
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).minuteView;
        o1 = ((api.com.google.android.material.timepicker.TimePickerView) self).selectionListener;
        ((api.android.view.View) o0).setOnClickListener(o1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).hourView;
        o1 = ((api.com.google.android.material.timepicker.TimePickerView) self).selectionListener;
        ((api.android.view.View) o0).setOnClickListener(o1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).minuteView;
        o1 = "android.view.View";
        ((api.com.google.android.material.chip.Chip) o0).setAccessibilityClassName(o1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).hourView;
        ((api.com.google.android.material.chip.Chip) o0).setAccessibilityClassName(o1);
        return;
    }

    /** setupDoubleTap()V */
    public static void setupDoubleTap(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.android.view.GestureDetector.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        o2 = api.com.google.android.material.timepicker.TimePickerView$2.$allocate();
        ((api.com.google.android.material.timepicker.TimePickerView$2) o2).$init(self);
        ((api.android.view.GestureDetector) o0).$init(o1, o2);
        o1 = api.com.google.android.material.timepicker.TimePickerView$3.$allocate();
        ((api.com.google.android.material.timepicker.TimePickerView$3) o1).$init(self, o0);
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).minuteView;
        ((api.android.view.View) o0).setOnTouchListener(o1);
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).hourView;
        ((api.android.view.View) o0).setOnTouchListener(o1);
        return;
    }

    /** updateSelection(Lcom/google/android/material/chip/Chip;Z)V */
    public static void updateSelection(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.chip.Chip) arg1).setChecked(arg2);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 2;
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                case 3:
                    api.androidx.core.view.ViewCompat.setAccessibilityLiveRegion(arg1, arg2);
                    return;
            }
        }
    }

    /** addOnRotateListener(Lcom/google/android/material/timepicker/ClockHandView$OnRotateListener;)V */
    public static void addOnRotateListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).clockHandView;
        ((api.com.google.android.material.timepicker.ClockHandView) o0).addOnRotateListener(arg1);
        return;
    }

    /** getCurrentLevel()I */
    public static int getCurrentLevel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).clockFace;
        i0 = ((api.com.google.android.material.timepicker.ClockFaceView) o0).getCurrentLevel();
        return i0;
    }

    /** onVisibilityChanged(Landroid/view/View;I)V */
    public static void onVisibilityChanged(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onVisibilityChanged(arg1, arg2);
                    if (arg1 != self) { block = 3; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.google.android.material.timepicker.TimePickerView) self).hourView;
                    arg2 = 8;
                    ((api.android.view.View) arg1).sendAccessibilityEvent(arg2);
                case 3:
                    return;
            }
        }
    }

    /** setActiveSelection(I)V */
    public static void setActiveSelection(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).minuteView;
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
                    ((api.com.google.android.material.timepicker.TimePickerView) self).updateSelection(o0, i1);
                    o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).hourView;
                    i1 = 10;
                    if (arg1 != i1) { block = 5; continue; }
                case 4:
                    i2 = i3;
                case 5:
                    ((api.com.google.android.material.timepicker.TimePickerView) self).updateSelection(o0, i2);
                    return;
            }
        }
    }

    /** setAnimateOnTouchUp(Z)V */
    public static void setAnimateOnTouchUp(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).clockHandView;
        ((api.com.google.android.material.timepicker.ClockHandView) o0).setAnimateOnTouchUp(arg1);
        return;
    }

    /** setCurrentLevel(I)V */
    public static void setCurrentLevel(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).clockFace;
        ((api.com.google.android.material.timepicker.ClockFaceView) o0).setCurrentLevel(arg1);
        return;
    }

    /** setHandRotation(F)V */
    public static void setHandRotation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).clockHandView;
        ((api.com.google.android.material.timepicker.ClockHandView) o0).setHandRotation(Float.intBitsToFloat(bits1));
        return;
    }

    /** setHandRotation(FZ)V */
    public static void setHandRotation$2(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).clockHandView;
        ((api.com.google.android.material.timepicker.ClockHandView) o0).setHandRotation(Float.intBitsToFloat(bits1), arg2);
        return;
    }

    /** setHourClickDelegate(Landroidx/core/view/AccessibilityDelegateCompat;)V */
    public static void setHourClickDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).minuteView;
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(o0, arg1);
        return;
    }

    /** setMinuteHourDelegate(Landroidx/core/view/AccessibilityDelegateCompat;)V */
    public static void setMinuteHourDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).hourView;
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(o0, arg1);
        return;
    }

    /** setOnActionUpListener(Lcom/google/android/material/timepicker/ClockHandView$OnActionUpListener;)V */
    public static void setOnActionUpListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).clockHandView;
        ((api.com.google.android.material.timepicker.ClockHandView) o0).setOnActionUpListener(arg1);
        return;
    }

    /** setOnDoubleTapListener(Lcom/google/android/material/timepicker/TimePickerView$OnDoubleTapListener;)V */
    public static void setOnDoubleTapListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.TimePickerView) self).onDoubleTapListener = arg1;
        return;
    }

    /** setOnPeriodChangeListener(Lcom/google/android/material/timepicker/TimePickerView$OnPeriodChangeListener;)V */
    public static void setOnPeriodChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.TimePickerView) self).onPeriodChangeListener = arg1;
        return;
    }

    /** setOnSelectionChangeListener(Lcom/google/android/material/timepicker/TimePickerView$OnSelectionChange;)V */
    public static void setOnSelectionChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.TimePickerView) self).onSelectionChangeListener = arg1;
        return;
    }

    /** setValues([Ljava/lang/String;I)V */
    public static void setValues(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).clockFace;
        ((api.com.google.android.material.timepicker.ClockFaceView) o0).setValues(arg1, arg2);
        return;
    }

    /** showToggle()V */
    public static void showToggle(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).toggle;
        i1 = 0;
        o1 = null;
        ((api.android.view.View) o0).setVisibility(i1);
        return;
    }

    /** updateTime(III)V */
    public static void updateTime(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.android.material.R$id.material_clock_period_pm_button;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.google.android.material.R$id.material_clock_period_am_button;
                case 3:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerView) self).toggle;
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) o0).check(arg1);
                    oA1 = ((api.android.view.View) self).getResources();
                    oA1 = ((api.android.content.res.Resources) oA1).getConfiguration();
                    oA1 = ((api.android.content.res.Configuration) oA1).locale;
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    oA3 = new api.java.lang.Object[] {(api.java.lang.Object) oA3};
                    o0 = "%02d";
                    oA3 = api.java.lang.String.format(oA1, o0, oA3);
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2};
                    oA1 = api.java.lang.String.format(oA1, o0, oA2);
                    oA2 = ((api.com.google.android.material.timepicker.TimePickerView) self).minuteView;
                    oA2 = ((api.android.widget.TextView) oA2).getText();
                    arg2 = api.android.text.TextUtils.$equals(oA2, oA3);
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.com.google.android.material.timepicker.TimePickerView) self).minuteView;
                    ((api.android.widget.TextView) oA2).setText(oA3);
                case 5:
                    oA2 = ((api.com.google.android.material.timepicker.TimePickerView) self).hourView;
                    oA2 = ((api.android.widget.TextView) oA2).getText();
                    arg2 = api.android.text.TextUtils.$equals(oA2, oA1);
                    if (arg2 != 0) { block = 7; continue; }
                case 6:
                    oA2 = ((api.com.google.android.material.timepicker.TimePickerView) self).hourView;
                    ((api.android.widget.TextView) oA2).setText(oA1);
                case 7:
                    return;
            }
        }
    }
}
