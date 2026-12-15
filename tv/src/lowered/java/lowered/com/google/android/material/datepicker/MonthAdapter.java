package lowered.com.google.android.material.datepicker;

/** MonthAdapter.java (com.google.android.material.datepicker.MonthAdapter) */
public final class MonthAdapter {
    public static final int MAXIMUM_GRID_CELLS = 0;
    public static final int MAXIMUM_WEEKS = 0;
    public static final int NO_DAY_NUMBER = -1;
    /** Lcom/google/android/material/datepicker/CalendarConstraints; */
    public Object calendarConstraints;
    /** Lcom/google/android/material/datepicker/CalendarStyle; */
    public Object calendarStyle;
    /** Lcom/google/android/material/datepicker/DateSelector; */
    public Object dateSelector;
    /** Lcom/google/android/material/datepicker/DayViewDecorator; */
    public Object dayViewDecorator;
    /** Lcom/google/android/material/datepicker/Month; */
    public Object month;
    /** Ljava/util/Collection; */
    public Object previouslySelectedDates;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        i1 = 4;
        i0 = ((api.java.util.Calendar) o0).getMaximum(i1);
        api.com.google.android.material.datepicker.MonthAdapter.MAXIMUM_WEEKS = i0;
        o0 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        i1 = 5;
        i0 = ((api.java.util.Calendar) o0).getMaximum(i1);
        o1 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        i2 = 7;
        i1 = ((api.java.util.Calendar) o1).getMaximum(i2);
        i0 = i0 + i1;
        i0 = i0 + -1;
        api.com.google.android.material.datepicker.MonthAdapter.MAXIMUM_GRID_CELLS = i0;
        return;
    }

    /** <init>(Lcom/google/android/material/datepicker/Month;Lcom/google/android/material/datepicker/DateSelector;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/DayViewDecorator;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.android.widget.BaseAdapter) self).$init();
        ((api.com.google.android.material.datepicker.MonthAdapter) self).month = arg1;
        ((api.com.google.android.material.datepicker.MonthAdapter) self).dateSelector = arg2;
        ((api.com.google.android.material.datepicker.MonthAdapter) self).calendarConstraints = arg3;
        ((api.com.google.android.material.datepicker.MonthAdapter) self).dayViewDecorator = arg4;
        arg1 = ((api.com.google.android.material.datepicker.DateSelector) arg2).getSelectedDays();
        ((api.com.google.android.material.datepicker.MonthAdapter) self).previouslySelectedDates = arg1;
        return;
    }

    /** getDayContentDescription(Landroid/content/Context;J)Ljava/lang/String; */
    public static Object getDayContentDescription(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        i3 = ((api.com.google.android.material.datepicker.MonthAdapter) self).isToday(arg2);
        i4 = ((api.com.google.android.material.datepicker.MonthAdapter) self).isStartOfRange(arg2);
        i5 = ((api.com.google.android.material.datepicker.MonthAdapter) self).isEndOfRange(arg2);
        o0 = arg1;
        l1 = arg2;
        arg1 = api.com.google.android.material.datepicker.DateStrings.getDayContentDescription(o0, l1, i3, i4, i5);
        return arg1;
    }

    /** initializeStyles(Landroid/content/Context;)V */
    public static void initializeStyles(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).calendarStyle;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.datepicker.CalendarStyle.$allocate();
                    ((api.com.google.android.material.datepicker.CalendarStyle) o0).$init(arg1);
                    ((api.com.google.android.material.datepicker.MonthAdapter) self).calendarStyle = o0;
                case 2:
                    return;
            }
        }
    }

    /** isSelected(J)Z */
    public static int isSelected(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).dateSelector;
                    o0 = ((api.com.google.android.material.datepicker.DateSelector) o0).getSelectedDays();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    l3 = api.com.google.android.material.datepicker.UtcDates.canonicalYearMonthDay(arg1);
                    l1 = api.com.google.android.material.datepicker.UtcDates.canonicalYearMonthDay(l1);
                    i1 = Long.compare(l3, l1);
                    if (i1 != 0) { block = 1; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
            }
        }
    }

    /** isToday(J)Z */
    public static int isToday(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.datepicker.UtcDates.getTodayCalendar();
                    l0 = ((api.java.util.Calendar) o0).getTimeInMillis();
                    iA1 = Long.compare(l0, arg1);
                    if (iA1 != 0) { block = 2; continue; }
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

    /** updateSelectedState(Landroid/widget/TextView;JI)V */
    public static void updateSelectedState(Object self, Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o10 = null, o12 = null, o14 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    l2 = arg2;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o9 = ((api.android.view.View) arg1).getContext();
                    o10 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).getDayContentDescription(o9, l2);
                    ((api.android.view.View) o1).setContentDescription(o10);
                    o4 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).calendarConstraints;
                    o4 = ((api.com.google.android.material.datepicker.CalendarConstraints) o4).getDateValidator();
                    i11 = ((api.com.google.android.material.datepicker.CalendarConstraints$DateValidator) o4).isValid(l2);
                    if (i11 == 0) { block = 9; continue; }
                case 3:
                    i4 = 1;
                    ((api.android.widget.TextView) o1).setEnabled(i4);
                    i4 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).isSelected(l2);
                    ((api.android.widget.TextView) o1).setSelected(i4);
                    if (i4 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).calendarStyle;
                    o2 = ((api.com.google.android.material.datepicker.CalendarStyle) o2).selectedDay;
                case 5:
                    o12 = o2;
                    i13 = i4;
                    block = 10; continue;
                case 6:
                    i2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).isToday(l2);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).calendarStyle;
                    o2 = ((api.com.google.android.material.datepicker.CalendarStyle) o2).todayDay;
                    block = 5; continue;
                case 8:
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).calendarStyle;
                    o2 = ((api.com.google.android.material.datepicker.CalendarStyle) o2).day;
                    block = 5; continue;
                case 9:
                    i2 = 0;
                    o2 = null;
                    ((api.android.widget.TextView) o1).setEnabled(i2);
                    o3 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).calendarStyle;
                    o3 = ((api.com.google.android.material.datepicker.CalendarStyle) o3).invalidDay;
                    i13 = i2;
                    o12 = o3;
                case 10:
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).dayViewDecorator;
                    if (o2 == null) { block = 13; continue; }
                case 11:
                    i3 = -1;
                    i14 = arg3;
                    if (i14 == i3) { block = 13; continue; }
                case 12:
                    o3 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).month;
                    i15 = ((api.com.google.android.material.datepicker.Month) o3).year;
                    i8 = ((api.com.google.android.material.datepicker.Month) o3).month;
                    o3 = o9;
                    i4 = i15;
                    i5 = i8;
                    i6 = arg3;
                    i7 = i11;
                    i16 = i8;
                    i8 = i13;
                    o2 = ((api.com.google.android.material.datepicker.DayViewDecorator) o2).getBackgroundColor(o3, i4, i5, i6, i7, i8);
                    ((api.com.google.android.material.datepicker.CalendarItemStyle) o12).styleItem(o1, o2);
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).dayViewDecorator;
                    i5 = i16;
                    o12 = ((api.com.google.android.material.datepicker.DayViewDecorator) o2).getCompoundDrawableLeft(o3, i4, i5, i6, i7, i8);
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).dayViewDecorator;
                    o8 = ((api.com.google.android.material.datepicker.DayViewDecorator) o2).getCompoundDrawableTop(o3, i4, i5, i6, i7, i8);
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).dayViewDecorator;
                    o14 = o8;
                    i8 = i13;
                    o8 = ((api.com.google.android.material.datepicker.DayViewDecorator) o2).getCompoundDrawableRight(o3, i4, i5, i6, i7, i8);
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).dayViewDecorator;
                    o17 = o10;
                    o10 = o8;
                    i8 = i13;
                    o2 = ((api.com.google.android.material.datepicker.DayViewDecorator) o2).getCompoundDrawableBottom(o3, i4, i5, i6, i7, i8);
                    ((api.android.widget.TextView) o1).setCompoundDrawables(o12, o14, o10, o2);
                    o2 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).dayViewDecorator;
                    o9 = o17;
                    o2 = ((api.com.google.android.material.datepicker.DayViewDecorator) o2).getContentDescription(o3, i4, i5, i6, i7, i8, o9);
                    ((api.android.view.View) o1).setContentDescription(o2);
                    block = 14; continue;
                case 13:
                    ((api.com.google.android.material.datepicker.CalendarItemStyle) o12).styleItem(o1);
                case 14:
                    return;
            }
        }
    }

    /** updateSelectedStateForDate(Lcom/google/android/material/datepicker/MaterialCalendarGridView;J)V */
    public static void updateSelectedStateForDate(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.datepicker.Month.create(arg2);
                    o1 = ((api.com.google.android.material.datepicker.MonthAdapter) self).month;
                    i0 = ((api.com.google.android.material.datepicker.Month) o0).$equals(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).month;
                    i0 = ((api.com.google.android.material.datepicker.Month) o0).getDayOfMonth(arg2);
                    o1 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) arg1).getAdapter();
                    i1 = ((api.com.google.android.material.datepicker.MonthAdapter) o1).dayToPosition(i0);
                    i2 = ((api.android.widget.AdapterView) arg1).getFirstVisiblePosition();
                    i1 = i1 - i2;
                    arg1 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    ((api.com.google.android.material.datepicker.MonthAdapter) self).updateSelectedState(arg1, arg2, i0);
                case 2:
                    return;
            }
        }
    }

    /** dayToPosition(I)I */
    public static int dayToPosition(Object self, int arg1) throws Throwable {
        int i0 = 0;
        arg1 = arg1 + -1;
        i0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).firstPositionInMonth();
        i0 = i0 + arg1;
        return i0;
    }

    /** firstPositionInMonth()I */
    public static int firstPositionInMonth(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).month;
        o1 = ((api.com.google.android.material.datepicker.MonthAdapter) self).calendarConstraints;
        i1 = ((api.com.google.android.material.datepicker.CalendarConstraints) o1).getFirstDayOfWeek();
        i0 = ((api.com.google.android.material.datepicker.Month) o0).daysFromStartOfWeekToFirstOfMonth(i1);
        return i0;
    }

    /** getCount()I */
    public static int getCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.datepicker.MonthAdapter.MAXIMUM_GRID_CELLS;
        return i0;
    }

    /** getItem(I)Ljava/lang/Long; */
    public static Object getItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).firstPositionInMonth();
                    if (arg1 < i0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).lastPositionInMonth();
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).month;
                    arg1 = ((api.com.google.android.material.datepicker.MonthAdapter) self).positionToDay(arg1);
                    l0 = ((api.com.google.android.material.datepicker.Month) o0).getDay(arg1);
                    oA1 = api.java.lang.Long.valueOf(l0);
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getItem(I)Ljava/lang/Object; */
    public static Object getItem$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.datepicker.MonthAdapter) self).getItem(arg1);
        return oA1;
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).month;
        i0 = ((api.com.google.android.material.datepicker.Month) o0).daysInWeek;
        arg1 = arg1 / i0;
        l0 = (long) arg1;
        return l0;
    }

    /** getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.datepicker.MonthAdapter) self).getView(arg1, arg2, arg3);
        return oA1;
    }

    /** getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/widget/TextView; */
    public static Object getView$2(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg3).getContext();
                    ((api.com.google.android.material.datepicker.MonthAdapter) self).initializeStyles(o0);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    i1 = 0;
                    o1 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) arg3).getContext();
                    arg2 = api.android.view.LayoutInflater.from(arg2);
                    i0 = api.com.google.android.material.R$layout.mtrl_calendar_day;
                    arg2 = ((api.android.view.LayoutInflater) arg2).inflate(i0, arg3, i1);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                case 2:
                    iA2 = ((api.com.google.android.material.datepicker.MonthAdapter) self).firstPositionInMonth();
                    iA2 = arg1 - iA2;
                    if (iA2 < 0) { block = 6; continue; }
                case 3:
                    arg3 = ((api.com.google.android.material.datepicker.MonthAdapter) self).month;
                    i2 = ((api.com.google.android.material.datepicker.Month) arg3).daysInMonth;
                    if (iA2 < i2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = 1;
                    iA2 = iA2 + i2;
                    ((api.android.view.View) o0).setTag(arg3);
                    arg3 = ((api.android.view.View) o0).getResources();
                    arg3 = ((api.android.content.res.Resources) arg3).getConfiguration();
                    arg3 = ((api.android.content.res.Configuration) arg3).locale;
                    o3 = api.java.lang.Integer.valueOf(iA2);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o4 = "%d";
                    arg3 = api.java.lang.String.format(arg3, o4, o3);
                    ((api.android.widget.TextView) o0).setText(arg3);
                    ((api.android.view.View) o0).setVisibility(i1);
                    ((api.android.widget.TextView) o0).setEnabled(i2);
                    block = 7; continue;
                case 6:
                    iA2 = 8;
                    ((api.android.view.View) o0).setVisibility(iA2);
                    ((api.android.widget.TextView) o0).setEnabled(i1);
                    iA2 = -1;
                case 7:
                    oA1 = ((api.com.google.android.material.datepicker.MonthAdapter) self).getItem(arg1);
                    if (oA1 != null) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    l1 = ((api.java.lang.Long) oA1).longValue();
                    ((api.com.google.android.material.datepicker.MonthAdapter) self).updateSelectedState(o0, l1, iA2);
                    return o0;
            }
        }
    }

    /** hasStableIds()Z */
    public static int hasStableIds(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isEndOfRange(J)Z */
    public static int isEndOfRange(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).dateSelector;
                    o0 = ((api.com.google.android.material.datepicker.DateSelector) o0).getSelectedRanges();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Pair.class);
                    o1 = ((api.androidx.core.util.Pair) o1).second;
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    i1 = Long.compare(l1, arg1);
                    if (i1 != 0) { block = 1; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
            }
        }
    }

    /** isFirstInRow(I)Z */
    public static int isFirstInRow(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).month;
                    i0 = ((api.com.google.android.material.datepicker.Month) o0).daysInWeek;
                    arg1 = arg1 % i0;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** isLastInRow(I)Z */
    public static int isLastInRow(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg1 = arg1 + i0;
                    o1 = ((api.com.google.android.material.datepicker.MonthAdapter) self).month;
                    i1 = ((api.com.google.android.material.datepicker.Month) o1).daysInWeek;
                    arg1 = arg1 % i1;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isStartOfRange(J)Z */
    public static int isStartOfRange(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).dateSelector;
                    o0 = ((api.com.google.android.material.datepicker.DateSelector) o0).getSelectedRanges();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Pair.class);
                    o1 = ((api.androidx.core.util.Pair) o1).first;
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    i1 = Long.compare(l1, arg1);
                    if (i1 != 0) { block = 1; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
            }
        }
    }

    /** lastPositionInMonth()I */
    public static int lastPositionInMonth(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).firstPositionInMonth();
        o1 = ((api.com.google.android.material.datepicker.MonthAdapter) self).month;
        i1 = ((api.com.google.android.material.datepicker.Month) o1).daysInMonth;
        i0 = i0 + i1;
        i0 = i0 + -1;
        return i0;
    }

    /** positionToDay(I)I */
    public static int positionToDay(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).firstPositionInMonth();
        arg1 = arg1 - i0;
        arg1 = arg1 + 1;
        return arg1;
    }

    /** updateSelectedStates(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V */
    public static void updateSelectedStates(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).previouslySelectedDates;
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    ((api.com.google.android.material.datepicker.MonthAdapter) self).updateSelectedStateForDate(arg1, l1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).dateSelector;
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.datepicker.DateSelector) o0).getSelectedDays();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    ((api.com.google.android.material.datepicker.MonthAdapter) self).updateSelectedStateForDate(arg1, l1);
                    block = 5; continue;
                case 7:
                    arg1 = ((api.com.google.android.material.datepicker.MonthAdapter) self).dateSelector;
                    arg1 = ((api.com.google.android.material.datepicker.DateSelector) arg1).getSelectedDays();
                    ((api.com.google.android.material.datepicker.MonthAdapter) self).previouslySelectedDates = arg1;
                case 8:
                    return;
            }
        }
    }

    /** withinMonth(I)Z */
    public static int withinMonth(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).firstPositionInMonth();
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.datepicker.MonthAdapter) self).lastPositionInMonth();
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }
}
