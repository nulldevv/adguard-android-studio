package lowered.com.google.android.material.timepicker;

/** TimePickerClockPresenter.java (com.google.android.material.timepicker.TimePickerClockPresenter) */
public final class TimePickerClockPresenter {
    public static final int DEGREES_PER_HOUR = 30;
    public static final int DEGREES_PER_MINUTE = 6;
    /** [Ljava/lang/String; */
    public static String[] HOUR_CLOCK_24_VALUES;
    /** [Ljava/lang/String; */
    public static String[] HOUR_CLOCK_VALUES;
    /** [Ljava/lang/String; */
    public static String[] MINUTE_CLOCK_VALUES;
    public boolean broadcasting;
    public float hourRotation;
    public float minuteRotation;
    /** Lcom/google/android/material/timepicker/TimeModel; */
    public Object time;
    /** Lcom/google/android/material/timepicker/TimePickerView; */
    public Object timePickerView;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null;
        o10 = "10";
        o11 = "11";
        o0 = "12";
        o1 = "1";
        o2 = "2";
        o3 = "3";
        o4 = "4";
        o5 = "5";
        o6 = "6";
        o7 = "7";
        o8 = "8";
        o9 = "9";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11};
        api.com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_VALUES = o0;
        o23 = "22";
        o24 = "23";
        o1 = "00";
        o2 = "1";
        o3 = "2";
        o4 = "3";
        o5 = "4";
        o6 = "5";
        o7 = "6";
        o8 = "7";
        o9 = "8";
        o10 = "9";
        o11 = "10";
        o12 = "11";
        o13 = "12";
        o14 = "13";
        o15 = "14";
        o16 = "15";
        o17 = "16";
        o18 = "17";
        o19 = "18";
        o20 = "19";
        o21 = "20";
        o22 = "21";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21, (api.java.lang.String) o22, (api.java.lang.String) o23, (api.java.lang.String) o24};
        api.com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_24_VALUES = o0;
        o11 = "50";
        o12 = "55";
        o1 = "00";
        o2 = "5";
        o3 = "10";
        o4 = "15";
        o5 = "20";
        o6 = "25";
        o7 = "30";
        o8 = "35";
        o9 = "40";
        o10 = "45";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12};
        api.com.google.android.material.timepicker.TimePickerClockPresenter.MINUTE_CLOCK_VALUES = o0;
        return;
    }

    /** <init>(Lcom/google/android/material/timepicker/TimePickerView;Lcom/google/android/material/timepicker/TimeModel;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).broadcasting = i0;
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView = arg1;
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time = arg2;
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).initialize();
        return;
    }

    /** access$000(Lcom/google/android/material/timepicker/TimePickerClockPresenter;)Lcom/google/android/material/timepicker/TimeModel; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) arg1).time;
        return arg1;
    }

    /** getHourClockValues()[Ljava/lang/String; */
    public static Object getHourClockValues(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).format;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_24_VALUES;
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_VALUES;
                case 3:
                    return o0;
            }
        }
    }

    /** getHourRotation()I */
    public static int getHourRotation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
        i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).getHourForDisplay();
        i0 = i0 * 30;
        i0 = i0 % 360;
        return i0;
    }

    /** performHapticFeedback(II)V */
    public static void performHapticFeedback(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) o0).minute;
                    if (i1 != arg2) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.google.android.material.timepicker.TimeModel) o0).hour;
                    if (arg2 == arg1) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    arg2 = 4;
                    ((api.android.view.View) oA1).performHapticFeedback(arg2);
                case 3:
                    return;
            }
        }
    }

    /** updateCurrentLevel()V */
    public static void updateCurrentLevel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) o0).selection;
                    i2 = 10;
                    i3 = 1;
                    if (i1 != i2) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) o0).format;
                    if (i1 != i3) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).hour;
                    i1 = 12;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    i3 = 2;
                case 4:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    ((api.com.google.android.material.timepicker.TimePickerView) o0).setCurrentLevel(i3);
                    return;
            }
        }
    }

    /** updateTime()V */
    public static void updateTime(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
        o1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
        i2 = ((api.com.google.android.material.timepicker.TimeModel) o1).period;
        i1 = ((api.com.google.android.material.timepicker.TimeModel) o1).getHourForDisplay();
        o3 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
        i3 = ((api.com.google.android.material.timepicker.TimeModel) o3).minute;
        ((api.com.google.android.material.timepicker.TimePickerView) o0).updateTime(i2, i1, i3);
        return;
    }

    /** updateValues()V */
    public static void updateValues(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_VALUES;
        o1 = "%d";
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).updateValues(o0, o1);
        o0 = api.com.google.android.material.timepicker.TimePickerClockPresenter.MINUTE_CLOCK_VALUES;
        o1 = "%02d";
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).updateValues(o0, o1);
        return;
    }

    /** updateValues([Ljava/lang/String;Ljava/lang/String;)V */
    public static void updateValues$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    o1 = ((api.android.view.View) o1).getResources();
                    o2 = ((Object[]) arg1)[i0];
                    o1 = api.com.google.android.material.timepicker.TimeModel.formatText(o1, o2, arg2);
                    ((Object[]) arg1)[i0] = o1;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
        i1 = 8;
        ((api.android.view.View) o0).setVisibility(i1);
        return;
    }

    /** initialize()V */
    public static void initialize$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).format;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    ((api.com.google.android.material.timepicker.TimePickerView) o0).showToggle();
                case 2:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    ((api.com.google.android.material.timepicker.TimePickerView) o0).addOnRotateListener(self);
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    ((api.com.google.android.material.timepicker.TimePickerView) o0).setOnSelectionChangeListener(self);
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    ((api.com.google.android.material.timepicker.TimePickerView) o0).setOnPeriodChangeListener(self);
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    ((api.com.google.android.material.timepicker.TimePickerView) o0).setOnActionUpListener(self);
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).updateValues();
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).invalidate();
                    return;
            }
        }
    }

    /** invalidate()V */
    public static void invalidate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).getHourRotation();
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).hourRotation = Float.intBitsToFloat(i0);
        o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
        i1 = ((api.com.google.android.material.timepicker.TimeModel) o0).minute;
        i1 = i1 * 6;
        i1 = Float.floatToRawIntBits((float) i1);
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).minuteRotation = Float.intBitsToFloat(i1);
        i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).selection;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).setSelection(i0, i1);
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).updateTime();
        return;
    }

    /** onActionUp(FZ)V */
    public static void onActionUp(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).broadcasting = i0;
                    o1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    i2 = ((api.com.google.android.material.timepicker.TimeModel) o1).minute;
                    i3 = ((api.com.google.android.material.timepicker.TimeModel) o1).hour;
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) o1).selection;
                    i4 = 10;
                    i5 = 0;
                    o5 = null;
                    if (i1 != i4) { block = 5; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).hourRotation);
                    ((api.com.google.android.material.timepicker.TimePickerView) oA1).setHandRotation(Float.intBitsToFloat(arg2), i5);
                    oA1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    oA1 = ((api.android.view.View) oA1).getContext();
                    oA2 = api.android.view.accessibility.AccessibilityManager.class;
                    oA1 = api.androidx.core.content.ContextCompat.getSystemService(oA1, oA2);
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.accessibility.AccessibilityManager.class);
                    if (oA1 == null) { block = 4; continue; }
                case 2:
                    bits1 = ((api.android.view.accessibility.AccessibilityManager) oA1).isTouchExplorationEnabled();
                    if (bits1 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    bits1 = 12;
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).setSelection(bits1, i0);
                    block = 8; continue;
                case 5:
                    bits1 = api.java.lang.Math.round(Float.intBitsToFloat(bits1));
                    if (arg2 != 0) { block = 7; continue; }
                case 6:
                    bits1 = bits1 + 15;
                    bits1 = bits1 / 30;
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    bits1 = bits1 * 5;
                    ((api.com.google.android.material.timepicker.TimeModel) o0).setMinute(bits1);
                    oA1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    bits1 = ((api.com.google.android.material.timepicker.TimeModel) oA1).minute;
                    bits1 = bits1 * 6;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).minuteRotation = Float.intBitsToFloat(bits1);
                case 7:
                    oA1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).minuteRotation);
                    ((api.com.google.android.material.timepicker.TimePickerView) oA1).setHandRotation(Float.intBitsToFloat(i0), arg2);
                case 8:
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).broadcasting = i5;
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).updateTime();
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).performHapticFeedback(i3, i2);
                    return;
            }
        }
    }

    /** onPeriodChange(I)V */
    public static void onPeriodChange(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
        ((api.com.google.android.material.timepicker.TimeModel) o0).setPeriod(arg1);
        return;
    }

    /** onRotate(FZ)V */
    public static void onRotate(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).broadcasting;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    i1 = ((api.com.google.android.material.timepicker.TimeModel) o0).hour;
                    i0 = ((api.com.google.android.material.timepicker.TimeModel) o0).minute;
                    bits1 = api.java.lang.Math.round(Float.intBitsToFloat(bits1));
                    o2 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    i3 = ((api.com.google.android.material.timepicker.TimeModel) o2).selection;
                    i4 = 12;
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    bits1 = bits1 + 3;
                    bits1 = bits1 / 6;
                    ((api.com.google.android.material.timepicker.TimeModel) o2).setMinute(bits1);
                    oA1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    bits1 = ((api.com.google.android.material.timepicker.TimeModel) oA1).minute;
                    bits1 = bits1 * 6;
                    l2 = Double.doubleToRawLongBits((double) bits1);
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l2)));
                    bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).minuteRotation = Float.intBitsToFloat(bits1);
                    block = 8; continue;
                case 4:
                    bits1 = bits1 + 15;
                    bits1 = bits1 / 30;
                    i2 = ((api.com.google.android.material.timepicker.TimeModel) o2).format;
                    i3 = 1;
                    if (i2 != i3) { block = 7; continue; }
                case 5:
                    bits1 = bits1 % 12;
                    o2 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    i2 = ((api.com.google.android.material.timepicker.TimePickerView) o2).getCurrentLevel();
                    i3 = 2;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    bits1 = bits1 + 12;
                case 7:
                    o2 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    ((api.com.google.android.material.timepicker.TimeModel) o2).setHour(bits1);
                    bits1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).getHourRotation();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).hourRotation = Float.intBitsToFloat(bits1);
                case 8:
                    if (arg2 != 0) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).updateTime();
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).performHapticFeedback(i1, i0);
                case 10:
                    return;
            }
        }
    }

    /** onSelectionChanged(I)V */
    public static void onSelectionChanged(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).setSelection(arg1, i0);
        return;
    }

    /** setSelection(IZ)V */
    public static void setSelection(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 12;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    ((api.com.google.android.material.timepicker.TimePickerView) o1).setAnimateOnTouchUp(i0);
                    o1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    ((api.com.google.android.material.timepicker.TimeModel) o1).selection = arg1;
                    o1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o2 = api.com.google.android.material.timepicker.TimePickerClockPresenter.MINUTE_CLOCK_VALUES;
                    block = 6; continue;
                case 5:
                    o2 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).getHourClockValues();
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i3 = api.com.google.android.material.R$string.material_minute_suffix;
                    block = 9; continue;
                case 8:
                    o3 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).time;
                    i3 = ((api.com.google.android.material.timepicker.TimeModel) o3).getHourContentDescriptionResId();
                case 9:
                    ((api.com.google.android.material.timepicker.TimePickerView) o1).setValues(o2, i3);
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).updateCurrentLevel();
                    o1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).minuteRotation);
                    block = 12; continue;
                case 11:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).hourRotation);
                case 12:
                    ((api.com.google.android.material.timepicker.TimePickerView) o1).setHandRotation(Float.intBitsToFloat(i0), arg2);
                    oA2 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    ((api.com.google.android.material.timepicker.TimePickerView) oA2).setActiveSelection(arg1);
                    oA1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    oA2 = api.com.google.android.material.timepicker.TimePickerClockPresenter$1.$allocate();
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    o0 = ((api.android.view.View) o0).getContext();
                    i1 = api.com.google.android.material.R$string.material_hour_selection;
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter$1) oA2).$init(self, o0, i1);
                    ((api.com.google.android.material.timepicker.TimePickerView) oA1).setMinuteHourDelegate(oA2);
                    oA1 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    oA2 = api.com.google.android.material.timepicker.TimePickerClockPresenter$2.$allocate();
                    o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
                    o0 = ((api.android.view.View) o0).getContext();
                    i1 = api.com.google.android.material.R$string.material_minute_selection;
                    ((api.com.google.android.material.timepicker.TimePickerClockPresenter$2) oA2).$init(self, o0, i1);
                    ((api.com.google.android.material.timepicker.TimePickerView) oA1).setHourClickDelegate(oA2);
                    return;
            }
        }
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.timepicker.TimePickerClockPresenter) self).timePickerView;
        i1 = 0;
        o1 = null;
        ((api.android.view.View) o0).setVisibility(i1);
        return;
    }
}
