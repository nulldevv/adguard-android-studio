package com.google.android.material.datepicker;

/** MaterialCalendar.java */
class MaterialCalendar$9 implements android.view.View.OnClickListener {
    final com.google.android.material.datepicker.MaterialCalendar this$0;
    final com.google.android.material.datepicker.MonthsPagerAdapter val$monthsPagerAdapter;

    public MaterialCalendar$9(com.google.android.material.datepicker.MaterialCalendar materialCalendar, com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter) {
        this.this$0 = materialCalendar;
        this.val$monthsPagerAdapter = monthsPagerAdapter;
    }

    public void onClick(android.view.View view) {
        com.google.android.material.datepicker.MaterialCalendar materialCalendar = this.this$0;
        androidx.recyclerview.widget.LinearLayoutManager linearLayoutManager = materialCalendar.getLayoutManager();
        int value = linearLayoutManager.findFirstVisibleItemPosition();
        int value2 = (value + 1);
        com.google.android.material.datepicker.MaterialCalendar materialCalendar2 = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView = com.google.android.material.datepicker.MaterialCalendar.access$000(materialCalendar2);
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = recyclerView.getAdapter();
        int value3 = adapter.getItemCount();
        if (value2 >= value3) {
            return;
        }
        com.google.android.material.datepicker.MaterialCalendar materialCalendar3 = this.this$0;
        com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter = this.val$monthsPagerAdapter;
        com.google.android.material.datepicker.Month month = monthsPagerAdapter.getPageMonth(value2);
        materialCalendar3.setCurrentMonth(month);
    }
}
