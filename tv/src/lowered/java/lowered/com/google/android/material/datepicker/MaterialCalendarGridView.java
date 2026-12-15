package lowered.com.google.android.material.datepicker;

/** MaterialCalendarGridView.java (com.google.android.material.datepicker.MaterialCalendarGridView) */
public final class MaterialCalendarGridView {
    /** Ljava/util/Calendar; */
    public Object dayCompute;
    public boolean nestedScrollable;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.GridView) self).$init(arg1, arg2, arg3);
                    arg1 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendar();
                    ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).dayCompute = arg1;
                    arg1 = ((api.android.view.View) self).getContext();
                    iA1 = api.com.google.android.material.datepicker.MaterialDatePicker.isFullscreen(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.com.google.android.material.R$id.cancel_button;
                    ((api.android.view.View) self).setNextFocusLeftId(iA1);
                    iA1 = api.com.google.android.material.R$id.confirm_button;
                    ((api.android.view.View) self).setNextFocusRightId(iA1);
                case 2:
                    arg1 = ((api.android.view.View) self).getContext();
                    iA1 = api.com.google.android.material.datepicker.MaterialDatePicker.isNestedScrollable(arg1);
                    ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).nestedScrollable = iA1;
                    arg1 = api.com.google.android.material.datepicker.MaterialCalendarGridView$1.$allocate();
                    ((api.com.google.android.material.datepicker.MaterialCalendarGridView$1) arg1).$init(self);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, arg1);
                    return;
            }
        }
    }

    /** gainFocus(ILandroid/graphics/Rect;)V */
    public static void gainFocus(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 33;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
                    arg1 = ((api.com.google.android.material.datepicker.MonthAdapter) oA1).lastPositionInMonth();
                    ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).setSelection(arg1);
                    block = 5; continue;
                case 2:
                    i0 = 130;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
                    arg1 = ((api.com.google.android.material.datepicker.MonthAdapter) oA1).firstPositionInMonth();
                    ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).setSelection(arg1);
                    block = 5; continue;
                case 4:
                    i0 = 1;
                    ((api.android.widget.GridView) self).$parent$onFocusChanged(i0, arg1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** getChildAtPosition(I)Landroid/view/View; */
    public static Object getChildAtPosition(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        i0 = ((api.android.widget.AdapterView) self).getFirstVisiblePosition();
        arg1 = arg1 - i0;
        oA1 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
        return oA1;
    }

    /** horizontalMidPoint(Landroid/view/View;)I */
    public static int horizontalMidPoint(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = ((api.android.view.View) arg1).getLeft();
        iA0 = ((api.android.view.View) arg1).getWidth();
        iA0 = iA0 / 2;
        i0 = i0 + iA0;
        return i0;
    }

    /** skipMonth(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Z */
    public static int skipMonth(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        long l1 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    if (arg2 == null) { block = 9; continue; }
                case 2:
                    if (arg3 == null) { block = 9; continue; }
                case 3:
                    if (arg4 != null) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    l1 = ((api.java.lang.Long) arg3).longValue();
                    lA1 = ((api.java.lang.Long) arg2).longValue();
                    iA1 = Long.compare(l1, lA1);
                    if (iA1 > 0) { block = 9; continue; }
                case 6:
                    lA1 = ((api.java.lang.Long) arg4).longValue();
                    l1 = ((api.java.lang.Long) arg1).longValue();
                    iA0 = Long.compare(lA1, l1);
                    if (iA0 >= 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return i0;
            }
        }
    }

    /** getAdapter()Landroid/widget/Adapter; */
    public static Object getAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
        return o0;
    }

    /** getAdapter()Landroid/widget/ListAdapter; */
    public static Object getAdapter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
        return o0;
    }

    /** getAdapter()Lcom/google/android/material/datepicker/MonthAdapter; */
    public static Object getAdapter$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.widget.GridView) self).$parent$getAdapter();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.datepicker.MonthAdapter.class);
        return o0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        o0 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
        ((api.android.widget.BaseAdapter) o0).notifyDataSetChanged();
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o15 = null, o17 = null, o18 = null, o19 = null, o24 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i25 = 0;
        long l4 = 0L, l10 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    o1 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).dateSelector;
                    o3 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).calendarStyle;
                    i4 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).firstPositionInMonth();
                    i5 = ((api.android.widget.AdapterView) self).getFirstVisiblePosition();
                    i4 = api.java.lang.Math.max(i4, i5);
                    i5 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).lastPositionInMonth();
                    i6 = ((api.android.widget.AdapterView) self).getLastVisiblePosition();
                    i5 = api.java.lang.Math.min(i5, i6);
                    o6 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).getItem(i4);
                    o7 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).getItem(i5);
                    o2 = ((api.com.google.android.material.datepicker.DateSelector) o2).getSelectedRanges();
                    o2 = ((api.java.util.Collection) o2).iterator();
                case 1:
                    i8 = ((api.java.util.Iterator) o2).hasNext();
                    if (i8 == 0) { block = 42; continue; }
                case 2:
                    o8 = ((api.java.util.Iterator) o2).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.core.util.Pair.class);
                    o9 = ((api.androidx.core.util.Pair) o8).first;
                    if (o9 == null) { block = 41; continue; }
                case 3:
                    o10 = ((api.androidx.core.util.Pair) o8).second;
                    if (o10 != null) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Long.class);
                    l10 = ((api.java.lang.Long) o9).longValue();
                    o8 = ((api.androidx.core.util.Pair) o8).second;
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Long.class);
                    l12 = ((api.java.lang.Long) o8).longValue();
                    i8 = api.com.google.android.material.datepicker.MaterialCalendarGridView.skipMonth(o6, o7, o9, o8);
                    if (i8 == 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i8 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    l14 = ((api.java.lang.Long) o6).longValue();
                    i9 = Long.compare(l10, l14);
                    i14 = 5;
                    if (i9 >= 0) { block = 14; continue; }
                case 8:
                    i9 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).isFirstInRow(i4);
                    if (i9 == 0) { block = 10; continue; }
                case 9:
                    i9 = 0;
                    o9 = null;
                    block = 13; continue;
                case 10:
                    if (i8 != 0) { block = 12; continue; }
                case 11:
                    i9 = i4 + -1;
                    o9 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).getChildAtPosition(i9);
                    i9 = ((api.android.view.View) o9).getRight();
                    block = 13; continue;
                case 12:
                    i9 = i4 + -1;
                    o9 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).getChildAtPosition(i9);
                    i9 = ((api.android.view.View) o9).getLeft();
                case 13:
                    i10 = i9;
                    i9 = i4;
                    block = 15; continue;
                case 14:
                    o9 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).dayCompute;
                    ((api.java.util.Calendar) o9).setTimeInMillis(l10);
                    o9 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).dayCompute;
                    i9 = ((api.java.util.Calendar) o9).get(i14);
                    i9 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).dayToPosition(i9);
                    o10 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).getChildAtPosition(i9);
                    i10 = api.com.google.android.material.datepicker.MaterialCalendarGridView.horizontalMidPoint(o10);
                case 15:
                    l16 = ((api.java.lang.Long) o7).longValue();
                    i11 = Long.compare(l12, l16);
                    if (i11 <= 0) { block = 22; continue; }
                case 16:
                    i11 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).isLastInRow(i5);
                    if (i11 == 0) { block = 18; continue; }
                case 17:
                    i11 = ((api.android.view.View) self).getWidth();
                    block = 21; continue;
                case 18:
                    if (i8 != 0) { block = 20; continue; }
                case 19:
                    o11 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).getChildAtPosition(i5);
                    i11 = ((api.android.view.View) o11).getRight();
                    block = 21; continue;
                case 20:
                    o11 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).getChildAtPosition(i5);
                    i11 = ((api.android.view.View) o11).getLeft();
                case 21:
                    i12 = i11;
                    i11 = i5;
                    block = 23; continue;
                case 22:
                    o11 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).dayCompute;
                    ((api.java.util.Calendar) o11).setTimeInMillis(l12);
                    o11 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).dayCompute;
                    i11 = ((api.java.util.Calendar) o11).get(i14);
                    i11 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).dayToPosition(i11);
                    o12 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).getChildAtPosition(i11);
                    i12 = api.com.google.android.material.datepicker.MaterialCalendarGridView.horizontalMidPoint(o12);
                case 23:
                    l13 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).getItemId(i9);
                    i13 = (int) l13;
                    i14 = i4;
                    i16 = i5;
                    l4 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).getItemId(i11);
                    i4 = (int) l4;
                case 24:
                    if (i13 > i4) { block = 40; continue; }
                case 25:
                    i5 = ((api.android.widget.GridView) self).getNumColumns();
                    i5 = i5 * i13;
                    i17 = ((api.android.widget.GridView) self).getNumColumns();
                    i17 = i5 + i17;
                    i15 = i17 + -1;
                    o17 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) o0).getChildAtPosition(i5);
                    i18 = ((api.android.view.View) o17).getTop();
                    o0 = ((api.com.google.android.material.datepicker.CalendarStyle) o3).day;
                    i0 = ((api.com.google.android.material.datepicker.CalendarItemStyle) o0).getTopInset();
                    i0 = i18 + i0;
                    i17 = ((api.android.view.View) o17).getBottom();
                    o18 = o1;
                    o1 = ((api.com.google.android.material.datepicker.CalendarStyle) o3).day;
                    i1 = ((api.com.google.android.material.datepicker.CalendarItemStyle) o1).getBottomInset();
                    i1 = i17 - i1;
                    if (i8 != 0) { block = 32; continue; }
                case 26:
                    if (i5 <= i9) { block = 28; continue; }
                case 27:
                    i5 = 0;
                    o5 = null;
                    block = 29; continue;
                case 28:
                    i5 = i10;
                case 29:
                    if (i11 <= i15) { block = 31; continue; }
                case 30:
                    i15 = ((api.android.view.View) self).getWidth();
                    block = 39; continue;
                case 31:
                    i15 = i12;
                    block = 39; continue;
                case 32:
                    if (i11 <= i15) { block = 34; continue; }
                case 33:
                    i15 = 0;
                    o15 = null;
                    block = 35; continue;
                case 34:
                    i15 = i12;
                case 35:
                    if (i5 <= i9) { block = 37; continue; }
                case 36:
                    i5 = ((api.android.view.View) self).getWidth();
                    block = 38; continue;
                case 37:
                    i5 = i10;
                case 38:
                    i25 = i15;
                    i15 = i5;
                    i5 = i25;
                case 39:
                    i5 = Float.floatToRawIntBits((float) i5);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i15 = Float.floatToRawIntBits((float) i15);
                    i1 = Float.floatToRawIntBits((float) i1);
                    o17 = o2;
                    o2 = ((api.com.google.android.material.datepicker.CalendarStyle) o3).rangeFill;
                    o19 = arg1;
                    i20 = i5;
                    i21 = i0;
                    i22 = i15;
                    i23 = i1;
                    o24 = o2;
                    ((api.android.graphics.Canvas) o19).drawRect(Float.intBitsToFloat(i20), Float.intBitsToFloat(i21), Float.intBitsToFloat(i22), Float.intBitsToFloat(i23), o24);
                    i13 = i13 + 1;
                    o0 = self;
                    o2 = o17;
                    o1 = o18;
                    block = 24; continue;
                case 40:
                    o0 = self;
                    i4 = i14;
                    i5 = i16;
                    block = 1; continue;
                case 41:
                    o0 = self;
                    block = 1; continue;
                case 42:
                    return;
            }
        }
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).gainFocus(arg2, arg3);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.widget.GridView) self).$parent$onFocusChanged(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.android.widget.GridView) self).$parent$onKeyDown(arg1, arg2);
                    i0 = 0;
                    o0 = null;
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA2 = ((api.android.widget.AdapterView) self).getSelectedItemPosition();
                    i1 = -1;
                    i2 = 1;
                    if (iA2 == i1) { block = 8; continue; }
                case 3:
                    iA2 = ((api.android.widget.AdapterView) self).getSelectedItemPosition();
                    o1 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
                    i1 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).firstPositionInMonth();
                    if (iA2 < i1) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    iA2 = 19;
                    if (iA2 != arg1) { block = 7; continue; }
                case 6:
                    oA1 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
                    arg1 = ((api.com.google.android.material.datepicker.MonthAdapter) oA1).firstPositionInMonth();
                    ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).setSelection(arg1);
                    return i2;
                case 7:
                    return i0;
                case 8:
                    return i2;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).nestedScrollable;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0xffffff;
                    i0 = -2147483648;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i0);
                    ((api.android.widget.GridView) self).$parent$onMeasure(arg1, arg2);
                    oA1 = ((api.android.view.View) self).getLayoutParams();
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.android.view.ViewGroup$LayoutParams) oA1).height = arg2;
                    block = 3; continue;
                case 2:
                    ((api.android.widget.GridView) self).$parent$onMeasure(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** setAdapter(Landroid/widget/Adapter;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.ListAdapter.class);
        ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).setAdapter(arg1);
        return;
    }

    /** setAdapter(Landroid/widget/ListAdapter;)V */
    public static void setAdapter$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.datepicker.MonthAdapter ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.GridView) self).$parent$setAdapter(arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.com.google.android.material.datepicker.MaterialCalendarGridView.class;
                    o0 = ((api.java.lang.Class) o0).getCanonicalName();
                    o1 = api.com.google.android.material.datepicker.MonthAdapter.class;
                    o1 = ((api.java.lang.Class) o1).getCanonicalName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "%1$s must have its Adapter set to a %2$s";
                    o0 = api.java.lang.String.format(o1, o0);
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setSelection(I)V */
    public static void setSelection(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
                    i0 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).firstPositionInMonth();
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) self).getAdapter();
                    arg1 = ((api.com.google.android.material.datepicker.MonthAdapter) oA1).firstPositionInMonth();
                    ((api.android.widget.GridView) self).$parent$setSelection(arg1);
                    block = 3; continue;
                case 2:
                    ((api.android.widget.GridView) self).$parent$setSelection(arg1);
                case 3:
                    return;
            }
        }
    }
}
