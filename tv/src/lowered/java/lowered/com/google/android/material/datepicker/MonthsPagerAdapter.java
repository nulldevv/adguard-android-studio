package lowered.com.google.android.material.datepicker;

/** MonthsPagerAdapter.java (com.google.android.material.datepicker.MonthsPagerAdapter) */
public final class MonthsPagerAdapter {
    /** Lcom/google/android/material/datepicker/CalendarConstraints; */
    public Object calendarConstraints;
    /** Lcom/google/android/material/datepicker/DateSelector; */
    public Object dateSelector;
    /** Lcom/google/android/material/datepicker/DayViewDecorator; */
    public Object dayViewDecorator;
    public int itemHeight;
    /** Lcom/google/android/material/datepicker/MaterialCalendar$OnDayClickListener; */
    public Object onDayClickListener;

    /** <init>(Landroid/content/Context;Lcom/google/android/material/datepicker/DateSelector;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/DayViewDecorator;Lcom/google/android/material/datepicker/MaterialCalendar$OnDayClickListener;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).$init();
                    o0 = ((api.com.google.android.material.datepicker.CalendarConstraints) arg3).getStart();
                    o1 = ((api.com.google.android.material.datepicker.CalendarConstraints) arg3).getEnd();
                    o2 = ((api.com.google.android.material.datepicker.CalendarConstraints) arg3).getOpenAt();
                    i0 = ((api.com.google.android.material.datepicker.Month) o0).compareTo(o2);
                    if (i0 > 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.datepicker.Month) o2).compareTo(o1);
                    if (i0 > 0) { block = 6; continue; }
                case 2:
                    i0 = api.com.google.android.material.datepicker.MonthAdapter.MAXIMUM_WEEKS;
                    i1 = api.com.google.android.material.datepicker.MaterialCalendar.getDayHeight(arg1);
                    i0 = i0 * i1;
                    i1 = api.com.google.android.material.datepicker.MaterialDatePicker.isFullscreen(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.com.google.android.material.datepicker.MaterialCalendar.getDayHeight(arg1);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    i0 = i0 + iA1;
                    ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).itemHeight = i0;
                    ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).calendarConstraints = arg3;
                    ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).dateSelector = arg2;
                    ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).dayViewDecorator = arg4;
                    ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).onDayClickListener = arg5;
                    iA1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).setHasStableIds(iA1);
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "currentPage cannot be after lastPage";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "firstPage cannot be after currentPage";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** access$000(Lcom/google/android/material/datepicker/MonthsPagerAdapter;)Lcom/google/android/material/datepicker/MaterialCalendar$OnDayClickListener; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) arg1).onDayClickListener;
        return arg1;
    }

    /** getItemCount()I */
    public static int getItemCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).calendarConstraints;
        i0 = ((api.com.google.android.material.datepicker.CalendarConstraints) o0).getMonthSpan();
        return i0;
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        long l0 = 0L;
        o0 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).calendarConstraints;
        o0 = ((api.com.google.android.material.datepicker.CalendarConstraints) o0).getStart();
        oA1 = ((api.com.google.android.material.datepicker.Month) o0).monthsLater(arg1);
        l0 = ((api.com.google.android.material.datepicker.Month) oA1).getStableId();
        return l0;
    }

    /** getPageMonth(I)Lcom/google/android/material/datepicker/Month; */
    public static Object getPageMonth(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).calendarConstraints;
        o0 = ((api.com.google.android.material.datepicker.CalendarConstraints) o0).getStart();
        oA1 = ((api.com.google.android.material.datepicker.Month) o0).monthsLater(arg1);
        return oA1;
    }

    /** getPageTitle(I)Ljava/lang/CharSequence; */
    public static Object getPageTitle(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).getPageMonth(arg1);
        oA1 = ((api.com.google.android.material.datepicker.Month) oA1).getLongName();
        return oA1;
    }

    /** getPosition(Lcom/google/android/material/datepicker/Month;)I */
    public static int getPosition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).calendarConstraints;
        o0 = ((api.com.google.android.material.datepicker.CalendarConstraints) o0).getStart();
        iA1 = ((api.com.google.android.material.datepicker.Month) o0).monthsUntil(arg1);
        return iA1;
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.datepicker.MonthsPagerAdapter$ViewHolder.class);
        ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).onBindViewHolder(arg1, arg2);
        return;
    }

    /** onBindViewHolder(Lcom/google/android/material/datepicker/MonthsPagerAdapter$ViewHolder;I)V */
    public static void onBindViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).calendarConstraints;
                    o0 = ((api.com.google.android.material.datepicker.CalendarConstraints) o0).getStart();
                    oA2 = ((api.com.google.android.material.datepicker.Month) o0).monthsLater(arg2);
                    o0 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter$ViewHolder) arg1).monthTitle;
                    o1 = ((api.com.google.android.material.datepicker.Month) oA2).getLongName();
                    ((api.android.widget.TextView) o0).setText(o1);
                    arg1 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter$ViewHolder) arg1).monthGrid;
                    i0 = api.com.google.android.material.R$id.month_grid;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.datepicker.MaterialCalendarGridView.class);
                    o0 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) arg1).getAdapter();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) arg1).getAdapter();
                    o0 = ((api.com.google.android.material.datepicker.MonthAdapter) o0).month;
                    i0 = ((api.com.google.android.material.datepicker.Month) oA2).$equals(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) arg1).invalidate();
                    oA2 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) arg1).getAdapter();
                    ((api.com.google.android.material.datepicker.MonthAdapter) oA2).updateSelectedStates(arg1);
                    block = 4; continue;
                case 3:
                    o0 = api.com.google.android.material.datepicker.MonthAdapter.$allocate();
                    o1 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).dateSelector;
                    o2 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).calendarConstraints;
                    o3 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).dayViewDecorator;
                    ((api.com.google.android.material.datepicker.MonthAdapter) o0).$init(oA2, o1, o2, o3);
                    arg2 = ((api.com.google.android.material.datepicker.Month) oA2).daysInWeek;
                    ((api.android.widget.GridView) arg1).setNumColumns(arg2);
                    ((api.com.google.android.material.datepicker.MaterialCalendarGridView) arg1).setAdapter(o0);
                case 4:
                    oA2 = api.com.google.android.material.datepicker.MonthsPagerAdapter$1.$allocate();
                    ((api.com.google.android.material.datepicker.MonthsPagerAdapter$1) oA2).$init(self, arg1);
                    ((api.android.widget.AdapterView) arg1).setOnItemClickListener(oA2);
                    return;
            }
        }
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object onCreateViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).onCreateViewHolder(arg1, arg2);
        return arg1;
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/MonthsPagerAdapter$ViewHolder; */
    public static Object onCreateViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.android.view.View) arg1).getContext();
                    oA2 = api.android.view.LayoutInflater.from(oA2);
                    i0 = api.com.google.android.material.R$layout.mtrl_calendar_month_labeled;
                    i1 = 0;
                    o1 = null;
                    oA2 = ((api.android.view.LayoutInflater) oA2).inflate(i0, arg1, i1);
                    oA2 = bridge.Runtime.cast(oA2, api.android.widget.LinearLayout.class);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    iA1 = api.com.google.android.material.datepicker.MaterialDatePicker.isFullscreen(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView$LayoutParams.$allocate();
                    i0 = -1;
                    i1 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) self).itemHeight;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) arg1).$init(i0, i1);
                    ((api.android.view.View) oA2).setLayoutParams(arg1);
                    arg1 = api.com.google.android.material.datepicker.MonthsPagerAdapter$ViewHolder.$allocate();
                    i0 = 1;
                    ((api.com.google.android.material.datepicker.MonthsPagerAdapter$ViewHolder) arg1).$init(oA2, i0);
                    return arg1;
                case 2:
                    arg1 = api.com.google.android.material.datepicker.MonthsPagerAdapter$ViewHolder.$allocate();
                    ((api.com.google.android.material.datepicker.MonthsPagerAdapter$ViewHolder) arg1).$init(oA2, i1);
                    return arg1;
            }
        }
    }
}
