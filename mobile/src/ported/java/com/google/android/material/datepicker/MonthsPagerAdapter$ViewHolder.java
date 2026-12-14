package com.google.android.material.datepicker;

/** MonthsPagerAdapter.java */
public class MonthsPagerAdapter$ViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    final com.google.android.material.datepicker.MaterialCalendarGridView monthGrid;
    final android.widget.TextView monthTitle;

    public MonthsPagerAdapter$ViewHolder(android.widget.LinearLayout linearLayout, boolean flag) {
        super((android.view.View) linearLayout);
        int value = com.google.android.material.R.id.month_title;
        android.view.View view = ((android.view.View) linearLayout).findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view;
        this.monthTitle = textView;
        androidx.core.view.ViewCompat.setAccessibilityHeading((android.view.View) textView, true);
        int value2 = com.google.android.material.R.id.month_grid;
        android.view.View view2 = ((android.view.View) linearLayout).findViewById(value2);
        com.google.android.material.datepicker.MaterialCalendarGridView materialCalendarGridView = (com.google.android.material.datepicker.MaterialCalendarGridView) view2;
        this.monthGrid = materialCalendarGridView;
        if (flag) {
            return;
        }
        ((android.view.View) textView).setVisibility(8);
    }
}
