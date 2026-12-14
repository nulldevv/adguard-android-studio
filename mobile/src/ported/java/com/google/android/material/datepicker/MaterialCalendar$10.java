package com.google.android.material.datepicker;

/** MaterialCalendar.java */
class MaterialCalendar$10 implements android.view.View.OnClickListener {
    final com.google.android.material.datepicker.MaterialCalendar this$0;
    final com.google.android.material.datepicker.MonthsPagerAdapter val$monthsPagerAdapter;

    public MaterialCalendar$10(com.google.android.material.datepicker.MaterialCalendar materialCalendar, com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter) {
        this.this$0 = materialCalendar;
        this.val$monthsPagerAdapter = monthsPagerAdapter;
    }

    public void onClick(android.view.View view) {
        com.google.android.material.datepicker.MaterialCalendar materialCalendar = this.this$0;
        androidx.recyclerview.widget.LinearLayoutManager linearLayoutManager = materialCalendar.getLayoutManager();
        int value = linearLayoutManager.findLastVisibleItemPosition();
        int value2 = (value + -1);
        if (value2 < 0) {
            return;
        }
        com.google.android.material.datepicker.MaterialCalendar materialCalendar2 = this.this$0;
        com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter = this.val$monthsPagerAdapter;
        com.google.android.material.datepicker.Month month = monthsPagerAdapter.getPageMonth(value2);
        materialCalendar2.setCurrentMonth(month);
    }
}
