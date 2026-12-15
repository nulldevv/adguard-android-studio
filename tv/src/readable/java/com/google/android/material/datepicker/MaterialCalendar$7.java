package com.google.android.material.datepicker;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$OnScrollListener;
import com.google.android.material.button.MaterialButton;

/** MaterialCalendar.java */
class MaterialCalendar$7 extends RecyclerView$OnScrollListener {
    final MaterialCalendar this$0;
    final MaterialButton val$monthDropSelect;
    final MonthsPagerAdapter val$monthsPagerAdapter;

    public MaterialCalendar$7(MaterialCalendar this$0, MonthsPagerAdapter val$monthsPagerAdapter, MaterialButton val$monthDropSelect) {
        this.this$0 = this$0;
        this.val$monthsPagerAdapter = val$monthsPagerAdapter;
        this.val$monthDropSelect = val$monthDropSelect;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int number) {
        if (number == 0) {
            recyclerView.announceForAccessibility(this.val$monthDropSelect.getText());
        }
    }

    public void onScrolled(RecyclerView recyclerView, int layoutManager, int number) {
        if (layoutManager < 0) {
            layoutManager = this.this$0.getLayoutManager().findFirstVisibleItemPosition();
        } else {
            layoutManager = this.this$0.getLayoutManager().findLastVisibleItemPosition();
        }

        MaterialCalendar.access$602(this.this$0, this.val$monthsPagerAdapter.getPageMonth(layoutManager));
        this.val$monthDropSelect.setText(this.val$monthsPagerAdapter.getPageTitle(layoutManager));
    }
}
