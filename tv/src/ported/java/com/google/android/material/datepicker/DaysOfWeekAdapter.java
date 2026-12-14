package com.google.android.material.datepicker;

/** DaysOfWeekAdapter.java */
class DaysOfWeekAdapter extends android.widget.BaseAdapter {
    private static final int CALENDAR_DAY_STYLE;
    private static final int NARROW_FORMAT = 4;
    private final java.util.Calendar calendar;
    private final int daysInWeek;
    private final int firstDayOfWeek;

    static {
        CALENDAR_DAY_STYLE = 4;
    }

    public DaysOfWeekAdapter() {
        super();
        java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        this.calendar = calendar;
        int value = calendar.getMaximum(7);
        this.daysInWeek = value;
        int value2 = calendar.getFirstDayOfWeek();
        this.firstDayOfWeek = value2;
    }

    public DaysOfWeekAdapter(int value) {
        super();
        java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        this.calendar = calendar;
        int value2 = calendar.getMaximum(7);
        this.daysInWeek = value2;
        this.firstDayOfWeek = value;
    }

    private int positionToDayOfWeek(int value) {
        int value2 = this.firstDayOfWeek;
        int value3 = (value + value2);
        int value4 = this.daysInWeek;
        if (value3 <= value4) {
            return value3;
        }
        return (value3 - value4);
    }

    public int getCount() {
        return this.daysInWeek;
    }

    public Integer getItemTyped(int value) {
        int value2 = this.daysInWeek;
        if (value < value2) {
            int value3 = this.positionToDayOfWeek(value);
            return Integer.valueOf(value3);
        }
        return null;
    }

    public Object getItem(int value) {
        Integer integer = this.getItemTyped(value);
        return integer;
    }

    public long getItemId(int value) {
        return 0L;
    }

    public android.view.View getView(int value, android.view.View view, android.view.ViewGroup viewGroup) {
        android.widget.TextView textView = (android.widget.TextView) view;
        if (view != null) {
            java.util.Calendar calendar2 = this.calendar;
            int value2 = this.positionToDayOfWeek(value);
            calendar2.set(7, value2);
            android.content.res.Resources resources = ((android.view.View) textView).getResources();
            android.content.res.Configuration configuration = resources.getConfiguration();
            java.util.Locale locale = configuration.locale;
            java.util.Calendar calendar3 = this.calendar;
            int value3 = com.google.android.material.datepicker.DaysOfWeekAdapter.CALENDAR_DAY_STYLE;
            String text = calendar3.getDisplayName(7, value3, locale);
            textView.setText((CharSequence) text);
            android.content.Context context = ((android.view.View) viewGroup).getContext();
            int value4 = com.google.android.material.R.string.mtrl_picker_day_of_week_column_header;
            String text2 = context.getString(value4);
            java.util.Calendar calendar4 = this.calendar;
            java.util.Locale locale2 = java.util.Locale.getDefault();
            String text3 = calendar4.getDisplayName(7, 2, locale2);
            Object[] array = new Object[] {text3};
            String text4 = String.format(text2, array);
            ((android.view.View) textView).setContentDescription((CharSequence) text4);
            return textView;
        }
        android.content.Context context2 = ((android.view.View) viewGroup).getContext();
        android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from(context2);
        int value5 = com.google.android.material.R.layout.mtrl_calendar_day_of_week;
        android.view.View view2 = layoutInflater.inflate(value5, viewGroup, false);
        android.widget.TextView textView2 = (android.widget.TextView) view2;
        java.util.Calendar calendar5 = this.calendar;
        int value6 = this.positionToDayOfWeek(value);
        calendar5.set(7, value6);
        android.content.res.Resources resources2 = ((android.view.View) textView2).getResources();
        android.content.res.Configuration configuration2 = resources2.getConfiguration();
        java.util.Locale locale3 = configuration2.locale;
        java.util.Calendar calendar6 = this.calendar;
        int value7 = com.google.android.material.datepicker.DaysOfWeekAdapter.CALENDAR_DAY_STYLE;
        String text5 = calendar6.getDisplayName(7, value7, locale3);
        textView2.setText((CharSequence) text5);
        android.content.Context context3 = ((android.view.View) viewGroup).getContext();
        int value8 = com.google.android.material.R.string.mtrl_picker_day_of_week_column_header;
        String text6 = context3.getString(value8);
        java.util.Calendar calendar7 = this.calendar;
        java.util.Locale locale4 = java.util.Locale.getDefault();
        String text7 = calendar7.getDisplayName(7, 2, locale4);
        Object[] array2 = new Object[] {text7};
        String text8 = String.format(text6, array2);
        ((android.view.View) textView2).setContentDescription((CharSequence) text8);
        return textView2;
    }
}
