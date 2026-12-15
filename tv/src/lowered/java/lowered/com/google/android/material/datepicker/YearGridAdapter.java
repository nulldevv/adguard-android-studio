package lowered.com.google.android.material.datepicker;

/** YearGridAdapter.java (com.google.android.material.datepicker.YearGridAdapter) */
public final class YearGridAdapter {
    /** Lcom/google/android/material/datepicker/MaterialCalendar; */
    public Object materialCalendar;

    /** <init>(Lcom/google/android/material/datepicker/MaterialCalendar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).$init();
        ((api.com.google.android.material.datepicker.YearGridAdapter) self).materialCalendar = arg1;
        return;
    }

    /** access$000(Lcom/google/android/material/datepicker/YearGridAdapter;)Lcom/google/android/material/datepicker/MaterialCalendar; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.datepicker.YearGridAdapter) arg1).materialCalendar;
        return arg1;
    }

    /** createYearClickListener(I)Landroid/view/View$OnClickListener; */
    public static Object createYearClickListener(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.datepicker.YearGridAdapter$1.$allocate();
        ((api.com.google.android.material.datepicker.YearGridAdapter$1) o0).$init(self, arg1);
        return o0;
    }

    /** getItemCount()I */
    public static int getItemCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.datepicker.YearGridAdapter) self).materialCalendar;
        o0 = ((api.com.google.android.material.datepicker.MaterialCalendar) o0).getCalendarConstraints();
        i0 = ((api.com.google.android.material.datepicker.CalendarConstraints) o0).getYearSpan();
        return i0;
    }

    /** getPositionForYear(I)I */
    public static int getPositionForYear(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.datepicker.YearGridAdapter) self).materialCalendar;
        o0 = ((api.com.google.android.material.datepicker.MaterialCalendar) o0).getCalendarConstraints();
        o0 = ((api.com.google.android.material.datepicker.CalendarConstraints) o0).getStart();
        i0 = ((api.com.google.android.material.datepicker.Month) o0).year;
        arg1 = arg1 - i0;
        return arg1;
    }

    /** getYearForPosition(I)I */
    public static int getYearForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.datepicker.YearGridAdapter) self).materialCalendar;
        o0 = ((api.com.google.android.material.datepicker.MaterialCalendar) o0).getCalendarConstraints();
        o0 = ((api.com.google.android.material.datepicker.CalendarConstraints) o0).getStart();
        i0 = ((api.com.google.android.material.datepicker.Month) o0).year;
        i0 = i0 + arg1;
        return i0;
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.datepicker.YearGridAdapter$ViewHolder.class);
        ((api.com.google.android.material.datepicker.YearGridAdapter) self).onBindViewHolder(arg1, arg2);
        return;
    }

    /** onBindViewHolder(Lcom/google/android/material/datepicker/YearGridAdapter$ViewHolder;I)V */
    public static void onBindViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.google.android.material.datepicker.YearGridAdapter) self).getYearForPosition(arg2);
                    o0 = ((api.com.google.android.material.datepicker.YearGridAdapter$ViewHolder) arg1).textView;
                    o1 = api.java.util.Locale.getDefault();
                    o2 = api.java.lang.Integer.valueOf(arg2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "%d";
                    o1 = api.java.lang.String.format(o1, o3, o2);
                    ((api.android.widget.TextView) o0).setText(o1);
                    o0 = ((api.com.google.android.material.datepicker.YearGridAdapter$ViewHolder) arg1).textView;
                    o1 = ((api.android.view.View) o0).getContext();
                    o1 = api.com.google.android.material.datepicker.DateStrings.getYearContentDescription(o1, arg2);
                    ((api.android.view.View) o0).setContentDescription(o1);
                    o0 = ((api.com.google.android.material.datepicker.YearGridAdapter) self).materialCalendar;
                    o0 = ((api.com.google.android.material.datepicker.MaterialCalendar) o0).getCalendarStyle();
                    o1 = api.com.google.android.material.datepicker.UtcDates.getTodayCalendar();
                    i2 = 1;
                    i3 = ((api.java.util.Calendar) o1).get(i2);
                    if (i3 != arg2) { block = 2; continue; }
                case 1:
                    o3 = ((api.com.google.android.material.datepicker.CalendarStyle) o0).todayYear;
                    block = 3; continue;
                case 2:
                    o3 = ((api.com.google.android.material.datepicker.CalendarStyle) o0).year;
                case 3:
                    o4 = ((api.com.google.android.material.datepicker.YearGridAdapter) self).materialCalendar;
                    o4 = ((api.com.google.android.material.datepicker.MaterialCalendar) o4).getDateSelector();
                    o4 = ((api.com.google.android.material.datepicker.DateSelector) o4).getSelectedDays();
                    o4 = ((api.java.util.Collection) o4).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Long.class);
                    l5 = ((api.java.lang.Long) o5).longValue();
                    ((api.java.util.Calendar) o1).setTimeInMillis(l5);
                    i5 = ((api.java.util.Calendar) o1).get(i2);
                    if (i5 != arg2) { block = 4; continue; }
                case 6:
                    o3 = ((api.com.google.android.material.datepicker.CalendarStyle) o0).selectedYear;
                    block = 4; continue;
                case 7:
                    o0 = ((api.com.google.android.material.datepicker.YearGridAdapter$ViewHolder) arg1).textView;
                    ((api.com.google.android.material.datepicker.CalendarItemStyle) o3).styleItem(o0);
                    arg1 = ((api.com.google.android.material.datepicker.YearGridAdapter$ViewHolder) arg1).textView;
                    oA2 = ((api.com.google.android.material.datepicker.YearGridAdapter) self).createYearClickListener(arg2);
                    ((api.android.view.View) arg1).setOnClickListener(oA2);
                    return;
            }
        }
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object onCreateViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.datepicker.YearGridAdapter) self).onCreateViewHolder(arg1, arg2);
        return arg1;
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/YearGridAdapter$ViewHolder; */
    public static Object onCreateViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        oA2 = ((api.android.view.View) arg1).getContext();
        oA2 = api.android.view.LayoutInflater.from(oA2);
        i0 = api.com.google.android.material.R$layout.mtrl_calendar_year;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.view.LayoutInflater) oA2).inflate(i0, arg1, i1);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
        oA2 = api.com.google.android.material.datepicker.YearGridAdapter$ViewHolder.$allocate();
        ((api.com.google.android.material.datepicker.YearGridAdapter$ViewHolder) oA2).$init(arg1);
        return oA2;
    }
}
