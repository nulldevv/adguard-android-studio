package com.google.android.material.datepicker;

/** YearGridAdapter.java */
class YearGridAdapter$1 implements android.view.View.OnClickListener {
    final com.google.android.material.datepicker.YearGridAdapter this$0;
    final int val$year;

    public YearGridAdapter$1(com.google.android.material.datepicker.YearGridAdapter yearGridAdapter, int value) {
        this.this$0 = yearGridAdapter;
        this.val$year = value;
    }

    public void onClick(android.view.View view) {
        int value = this.val$year;
        com.google.android.material.datepicker.YearGridAdapter yearGridAdapter = this.this$0;
        com.google.android.material.datepicker.MaterialCalendar materialCalendar = com.google.android.material.datepicker.YearGridAdapter.access$000(yearGridAdapter);
        com.google.android.material.datepicker.Month month = materialCalendar.getCurrentMonth();
        int value2 = month.month;
        com.google.android.material.datepicker.Month month2 = com.google.android.material.datepicker.Month.create(value, value2);
        com.google.android.material.datepicker.YearGridAdapter yearGridAdapter2 = this.this$0;
        com.google.android.material.datepicker.MaterialCalendar materialCalendar2 = com.google.android.material.datepicker.YearGridAdapter.access$000(yearGridAdapter2);
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints = materialCalendar2.getCalendarConstraints();
        com.google.android.material.datepicker.Month month3 = calendarConstraints.clamp(month2);
        com.google.android.material.datepicker.YearGridAdapter yearGridAdapter3 = this.this$0;
        com.google.android.material.datepicker.MaterialCalendar materialCalendar3 = com.google.android.material.datepicker.YearGridAdapter.access$000(yearGridAdapter3);
        materialCalendar3.setCurrentMonth(month3);
        com.google.android.material.datepicker.YearGridAdapter yearGridAdapter4 = this.this$0;
        com.google.android.material.datepicker.MaterialCalendar materialCalendar4 = com.google.android.material.datepicker.YearGridAdapter.access$000(yearGridAdapter4);
        com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector = com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.DAY;
        materialCalendar4.setSelector(calendarSelector);
    }
}
